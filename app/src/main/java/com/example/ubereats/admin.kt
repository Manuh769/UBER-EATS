package com.example.ubereats

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject

class Admin : AppCompatActivity() {

    private val productList = mutableListOf<Map<String, Any>>()

    private val PICK_IMAGE_REQUEST = 1
    private var selectedImageUri: Uri? = null
    private lateinit var adminProductContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        // ✅ Initialize container FIRST (prevents crash)
        adminProductContainer = findViewById(R.id.adminProductContainer)

        // ✅ Initialize views
        val etName = findViewById<EditText>(R.id.etProductName)
        val etDesc = findViewById<EditText>(R.id.etProductDesc)
        val etCategory = findViewById<EditText>(R.id.etProductCategory)
        val etPrice = findViewById<EditText>(R.id.etProductPrice)
        val ivPreview = findViewById<ImageView>(R.id.ivProductPreview)
        val btnSelectImage = findViewById<Button>(R.id.btnSelectImage)
        val btnAdd = findViewById<Button>(R.id.btnAddProduct)
        val btnDelete = findViewById<Button>(R.id.btnDeleteProduct)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // ✅ Load products
        loadProducts()
        if (productList.isEmpty()) {
            addFallbackProducts()
            saveProducts()
        }

        displayProductList()

        // =============================
        // SELECT IMAGE
        // =============================
        btnSelectImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // =============================
        // ADD PRODUCT
        // =============================
        btnAdd.setOnClickListener {

            val name = etName.text.toString().trim()
            val desc = etDesc.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val priceText = etPrice.text.toString().trim()

            if (name.isEmpty() || desc.isEmpty() || category.isEmpty() || priceText.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val price = priceText.toIntOrNull()
            if (price == null) {
                Toast.makeText(this, "Enter valid price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val imageValue = selectedImageUri?.toString() ?: ""

            productList.add(
                mapOf(
                    "name" to name,
                    "desc" to desc,
                    "category" to category,
                    "price" to price,
                    "image" to imageValue
                )
            )

            saveProducts()
            displayProductList()

            Toast.makeText(this, "Product Added!", Toast.LENGTH_SHORT).show()

            clearFields(etName, etDesc, etCategory, etPrice)
            ivPreview.setImageDrawable(null)
            selectedImageUri = null
        }

        // =============================
        // DELETE PRODUCT BY NAME
        // =============================
        btnDelete.setOnClickListener {

            val name = etName.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter product name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val removed = productList.removeAll { it["name"] == name }

            if (removed) {
                saveProducts()
                displayProductList()
                Toast.makeText(this, "Product Deleted!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            }

            etName.text.clear()
        }

        // =============================
        // LOGOUT
        // =============================
        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    // =============================
    // IMAGE RESULT
    // =============================
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {
            selectedImageUri = data.data
            findViewById<ImageView>(R.id.ivProductPreview)
                .setImageURI(selectedImageUri)
        }
    }

    // =============================
    // CLEAR FIELDS
    // =============================
    private fun clearFields(vararg fields: EditText) {
        for (et in fields) et.text.clear()
    }

    // =============================
    // FALLBACK PRODUCTS
    // =============================
    private fun addFallbackProducts() {

        productList.addAll(
            listOf(
                mapOf(
                    "name" to "Beef",
                    "desc" to "Grilled beef",
                    "category" to "Meat",
                    "price" to 650,
                    "image" to ""
                ),
                mapOf(
                    "name" to "Pizza",
                    "desc" to "Hot pizza",
                    "category" to "Fast Food",
                    "price" to 750,
                    "image" to ""
                ),
                mapOf(
                    "name" to "Burger",
                    "desc" to "Beef burger",
                    "category" to "Fast Food",
                    "price" to 450,
                    "image" to ""
                )
            )
        )
    }

    // =============================
    // SAVE PRODUCTS
    // =============================
    private fun saveProducts() {

        val prefs = getSharedPreferences("admin_prefs", Context.MODE_PRIVATE)
        val jsonArray = JSONArray()

        for (product in productList) {
            val obj = JSONObject()
            obj.put("name", product["name"])
            obj.put("desc", product["desc"])
            obj.put("category", product["category"])
            obj.put("price", product["price"])
            obj.put("image", product["image"])
            jsonArray.put(obj)
        }

        prefs.edit().putString("products", jsonArray.toString()).apply()
    }

    // =============================
    // LOAD PRODUCTS
    // =============================
    private fun loadProducts() {

        val prefs = getSharedPreferences("admin_prefs", Context.MODE_PRIVATE)
        val jsonStr = prefs.getString("products", null) ?: return

        val jsonArray = JSONArray(jsonStr)
        productList.clear()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)

            productList.add(
                mapOf(
                    "name" to obj.getString("name"),
                    "desc" to obj.getString("desc"),
                    "category" to obj.getString("category"),
                    "price" to obj.getInt("price"),
                    "image" to obj.getString("image")
                )
            )
        }
    }

    // =============================
    // DISPLAY PRODUCTS
    // =============================
    private fun displayProductList() {

        adminProductContainer.removeAllViews()

        for (product in productList) {

            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.HORIZONTAL
            layout.setPadding(0, 12, 0, 12)

            val tv = TextView(this)
            tv.text = "${product["name"]} - ${product["category"]} - KSh ${product["price"]}"
            tv.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)

            val btnDelete = Button(this)
            btnDelete.text = "Delete"

            btnDelete.setOnClickListener {
                productList.remove(product)
                saveProducts()
                displayProductList()
                Toast.makeText(this, "${product["name"]} deleted!", Toast.LENGTH_SHORT).show()
            }

            layout.addView(tv)
            layout.addView(btnDelete)
            adminProductContainer.addView(layout)
        }
    }
}