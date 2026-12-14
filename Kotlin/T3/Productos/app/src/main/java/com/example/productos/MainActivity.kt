package com.example.productos

import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.productos.adapter.ProductAdapter
import com.example.productos.databinding.ActivityMainBinding
import com.example.productos.model.Product
import com.example.productos.model.ProductReponse
import com.google.gson.Gson
import org.json.JSONArray
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapterProducts: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        instances()
        initGUI()
        getAllProducts()

        // adapter
        // XML
        // Adapter -> class ViewHolder
        // juntar recycler + holder
        // crea un adapter
        // asignalo a binding.recyclerProductos;
        // como se renderiza
    }

    private fun initGUI() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Mi titulo"
        binding.recyclerProductos.adapter = adapterProducts
        binding.recyclerProductos.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.VERTICAL,
                false
            )
    }

    private fun instances() {
        adapterProducts = ProductAdapter(this)
    }

    fun getAllProducts() {
        val url = "https://dummyjson.com/products"
        val productRequest: JsonObjectRequest = JsonObjectRequest(
            url,
            {
                // Log.v("volley_test","OK "+it.toString())
                procesarResponse(it)
            },
            { Log.v("volley_test", "error " + it.toString()) })
        Volley.newRequestQueue(this).add(productRequest)
    }

    fun getAllCategories() {
        // https://dummyjson.com/products/categories
    }

    fun procesarResponse(response: JSONObject): Unit {
        val gson = Gson()
        /*val responseProduct: ProductReponse = gson.fromJson(
            response.toString(),
            ProductReponse::class.java
        )
        responseProduct.products*/

        val arrayProducts: JSONArray = response.getJSONArray("products")
        for (i in 0 until arrayProducts.length()) {
            val productJSON = arrayProducts.getJSONObject(i)
            val product: Product = gson.fromJson(productJSON.toString(), Product::class.java)
            // val name = productJSON.getString("title")
            // Log.v("volley_test", product.description.toString())
            adapterProducts.addProduct(product)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(com.example.productos.R.menu.main_menu,menu)

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId){
            R.id.menu_exit ->{
                finish()
            }
            R.id.menu_favs ->{}
            R.id.menu_shop ->{}
        }

        return true
    }
}