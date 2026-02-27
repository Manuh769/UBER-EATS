package com.example.ubereats

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class HomeActivity: AppCompatActivity() {

    private lateinit var foodContainer: LinearLayout
    private lateinit var tvCartTotal: TextView
    private lateinit var cartBadge: TextView
    private lateinit var searchEditText: EditText

    private var cartTotal = 0
    private val cartMap = mutableMapOf<String, Int>()

    // List of products: Name, Price, Drawable filename
    private val foodList = listOf(
        Triple("Burger", 450, "burger"),
        Triple("Pizza", 800, "pizza"),
        Triple("Mango", 200, "mango"),
        Triple("Pineapple", 150, "pineapple"),
        Triple("Chicken", 550, "chicken"),
        Triple("Nyama Choma", 650, "nyamachoma")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Bind views
        foodContainer = findViewById(R.id.foodContainer)
        tvCartTotal = findViewById(R.id.tvCartTotal)
        cartBadge = findViewById(R.id.cartBadge)
        searchEditText = findViewById(R.id.searchEditText)

        cartBadge.visibility = View.GONE

        // Display all products
        displayFoods(foodList)

        // Search functionality
        setupSearch()

        // Bottom navigation clicks
        setupBottomNavigation()
    }

    // ===== SEARCH FUNCTION =====
    private fun setupSearch() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = foodList.filter {
                    it.first.contains(text.toString(), ignoreCase = true)
                }
                displayFoods(filtered)
            }
        })
    }

    // ===== BOTTOM NAVIGATION =====
    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            Toast.makeText(this, "Already on Home", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.navOrders).setOnClickListener {
            startActivity(Intent(this, OrderSuccessActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navCart).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            intent.putExtra("cartMap", HashMap(cartMap))
            intent.putExtra("cartTotal", cartTotal)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    // ===== DISPLAY PRODUCTS =====
    private fun displayFoods(list: List<Triple<String, Int, String>>) {
        foodContainer.removeAllViews()

        for ((name, price, imageName) in list) {
            val resId = resources.getIdentifier(imageName, "drawable", packageName)

            val layout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(20, 20, 20, 20)
            }

            val image = ImageView(this).apply {
                layoutParams = LinearLayout.LayoutParams(200, 200)
                setImageResource(resId)
            }

            val infoLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(20, 0, 0, 0)
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }

            val tvName = TextView(this).apply {
                text = name
                textSize = 18f
            }

            val tvPrice = TextView(this).apply {
                text = "KSh $price"
            }

            val btnAdd = Button(this).apply {
                text = "Add to Cart"
                setOnClickListener {
                    cartTotal += price
                    tvCartTotal.text = "KSh $cartTotal"

                    cartMap[name] = (cartMap[name] ?: 0) + 1
                    val totalItems = cartMap.values.sum()
                    cartBadge.visibility = if (totalItems > 0) View.VISIBLE else View.GONE
                    cartBadge.text = totalItems.toString()

                    Toast.makeText(this@HomeActivity, "$name added to cart", Toast.LENGTH_SHORT).show()
                }
            }

            infoLayout.addView(tvName)
            infoLayout.addView(tvPrice)
            infoLayout.addView(btnAdd)

            layout.addView(image)
            layout.addView(infoLayout)

            foodContainer.addView(layout)
        }
    }
}