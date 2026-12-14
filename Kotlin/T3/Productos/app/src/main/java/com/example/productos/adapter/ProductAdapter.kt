package com.example.productos.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.productos.R
import com.example.productos.databinding.ItemProductBinding
import com.example.productos.model.Product
import com.google.android.material.snackbar.Snackbar
import com.squareup.picasso.Picasso

class ProductAdapter(
    val context: Context
) : RecyclerView.Adapter<ProductAdapter.MyHolder>() {

    val list: ArrayList<Product> = arrayListOf()

    inner class MyHolder(var binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.toolbarProduct.inflateMenu(R.menu.product_menu)
            binding.toolbarProduct.setOnMenuItemClickListener {

                when (it.itemId) {
                    R.id.menu_favs_product -> {
                        Snackbar.make(
                            binding.root, "El precio es " + list[bindingAdapterPosition].price,
                            Snackbar.LENGTH_SHORT
                        ).show()
                    }

                    R.id.menu_shop_product -> {}
                }

                return@setOnMenuItemClickListener true
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHolder {
        val binding: ItemProductBinding = ItemProductBinding
            .inflate(LayoutInflater.from(context), parent, false)
        return MyHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyHolder,
        position: Int
    ) {
        val product: Product = list[position]
        holder.binding.tituleProduct.text = product.title
        Picasso.get().load(product.thumbnail)
            .into(holder.binding.imageProduct)
        holder.binding.toolbarProduct.title = product.category


    }

    override fun getItemCount(): Int {
        return list.size;
    }

    fun addProduct(product: Product) {
        list.add(product)
        // notifyDataSetChanged()
        notifyItemInserted(list.size - 1)
    }


}