package com.example.ubereats


import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var cartContainer: LinearLayout
    private lateinit var tvCartTotal: TextView

    private var cartTotal = 0
    private lateinit var cartMap: HashMap<String, Int>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        cartContainer = findViewById(R.id.cartContainer)
        tvCartTotal = findViewById(R.id.tvCartTotal)



        // Receive data from HomeActivity
        cartTotal = intent.getIntExtra("cartTotal", 0)
        cartMap = intent.getSerializableExtra("cartMap") as? HashMap<String, Int>
            ?: hashMapOf()

        displayCart()

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putExtra("cartTotal", cartTotal)
            intent.putExtra("cartMap", cartMap)
            startActivity(intent)
        }
    }

    private fun displayCart() {

        cartContainer.removeAllViews()

        if (cartMap.isEmpty()) {
            val tv = TextView(this)
            tv.text = "Cart is empty"
            tv.textSize = 18f
            cartContainer.addView(tv)
            return
        }

        for ((name, qty) in cartMap) {

            val price = getPrice(name)
            val itemTotal = price * qty

            val tv = TextView(this)
            tv.text = "$name  x$qty   —   KSh $itemTotal"
            tv.textSize = 16f
            tv.setPadding(0, 8, 0, 8)

            cartContainer.addView(tv)
        }

        tvCartTotal.text = "Total: KSh $cartTotal"
    }

    private fun getPrice(name: String): Int {
        return when (name) {
            "Mango" -> 200
            "Pineapple" -> 150
            "Chicken" -> 550
            "Fruit Salad" -> 300
            "Beef" -> 650
            "Pizza" -> 750
            "Burger" -> 450
            else -> 0
        }
    }
}