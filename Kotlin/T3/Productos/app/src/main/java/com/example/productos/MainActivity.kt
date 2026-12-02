package com.example.productos

import android.R
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.productos.databinding.ActivityMainBinding
import com.example.productos.model.Product
import com.example.productos.model.ProductReponse
import com.google.gson.Gson
import org.json.JSONArray
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getAllProducts()
    }

    fun getAllProducts() {
        val url = "https://dummyjson.com/products"
        val productRequest: JsonObjectRequest = JsonObjectRequest(url,
            {
                // Log.v("volley_test","OK "+it.toString())
                procesarResponse(it)
            },
            { Log.v("volley_test","error "+it.toString())})
        Volley.newRequestQueue(this).add(productRequest)
    }

    fun getAllCategories(){
        // https://dummyjson.com/products/categories
    }


    fun procesarResponse(response: JSONObject): Unit {
        val gson = Gson()
        val responseProduct: ProductReponse = gson.fromJson(response.toString(),
            ProductReponse::class.java)
        responseProduct.products

        val arrayProducts: JSONArray = response.getJSONArray("products")
        for (i in 0 until  arrayProducts.length()){
            val productJSON = arrayProducts.getJSONObject(i)
            val product: Product = gson.fromJson(productJSON.toString(), Product::class.java)
            // val name = productJSON.getString("title")
            Log.v("volley_test",product.description.toString() )

        }
    }
}