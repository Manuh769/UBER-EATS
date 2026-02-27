package com.example.ubereats

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

// Data class to represent a food item
data class Food(
    val name: String,
    val desc: String,
    val category: String,
    val price: Int,
    val imageRes: Int
)

class Item_foodActivity : AppCompatActivity() {

    private lateinit var foodContainer: LinearLayout
    private lateinit var tvCartTotal: TextView
    private var cartTotal = 0
    private val cartMap = mutableMapOf<String, Int>()
    private lateinit var foodList: List<Food>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        foodContainer = findViewById(R.id.foodContainer)
        tvCartTotal = findViewById(R.id.tvCartTotal)
        val searchEditText = findViewById<EditText>(R.id.searchEditText)

        // Load food items dynamically from drawable
        foodList = loadFoodsFromDrawable()
        displayFoods(foodList)

        // Search functionality
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = foodList.filter {
                    it.name.contains(text.toString(), true) ||
                            it.category.contains(text.toString(), true)
                }
                displayFoods(filtered)
            }
        })

        // Bottom navigation clicks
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

    // Load all food items from drawable dynamically
    private fun loadFoodsFromDrawable(): List<Food> {
        val foodData = listOf(
            "mango" to Triple("Fruits", "Fresh mango", 200),
            "pineapple" to Triple("Fruits", "Juicy pineapple", 150),
            "chicken" to Triple("Meat", "Fried Chicken", 550),
            "nyamachoma" to Triple("Meat", "Grilled beef", 650),
            "pizza" to Triple("Fast Food", "Hot pizza", 750),
            "burger" to Triple("Fast Food", "Beef burger", 450)
        )

        val foods = mutableListOf<Food>()
        for ((fileName, info) in foodData) {
            val resId = resources.getIdentifier(fileName, "drawable", packageName)
            if (resId != 0) {
                foods.add(Food(fileName.capitalize(), info.second, info.first, info.third, resId))
            }
        }
        return foods
    }

    // Display all food items in the LinearLayout
    private fun displayFoods(list: List<Food>) {
        foodContainer.removeAllViews()
        val inflater = LayoutInflater.from(this)

        for (food in list) {
            val view = inflater.inflate(R.layout.activity_item_food, foodContainer, false)

            val ivFood = view.findViewById<ImageView>(R.id.ivFoodImage)
            val tvCategory = view.findViewById<TextView>(R.id.tvCategory)
            val tvName = view.findViewById<TextView>(R.id.tvFoodName)
            val tvDesc = view.findViewById<TextView>(R.id.tvFoodDescription)
            val tvPrice = view.findViewById<TextView>(R.id.tvPrice)
            val btnAdd = view.findViewById<ImageView>(R.id.btnAddToCart)

            ivFood.setImageResource(food.imageRes)
            tvCategory.text = food.category
            tvName.text = food.name
            tvDesc.text = food.desc
            tvPrice.text = "KSh ${food.price}"

            btnAdd.setOnClickListener {
                cartTotal += food.price
                tvCartTotal.text = "KSh $cartTotal"
                cartMap[food.name] = (cartMap[food.name] ?: 0) + 1
                Toast.makeText(this, "${food.name} added to cart!", Toast.LENGTH_SHORT).show()
            }

            foodContainer.addView(view)
        }
    }
}