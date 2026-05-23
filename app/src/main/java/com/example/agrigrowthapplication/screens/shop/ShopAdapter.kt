package com.example.agrigrowthapplication.screens.shop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Shop

class ShopAdapter(private val shops: List<Shop>, private val photoUrlBuilder: (String) -> String) : RecyclerView.Adapter<ShopAdapter.ShopViewHolder>() {

    inner class ShopViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val photo: ImageView = itemView.findViewById(R.id.imgShop)
        val name: TextView = itemView.findViewById(R.id.txtShopName)
        val address: TextView = itemView.findViewById(R.id.txtShopAddress)
        val rating: TextView = itemView.findViewById(R.id.txtShopRating)
        val openBadge: TextView = itemView.findViewById(R.id.txtShopOpen)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shop, parent, false)
        return ShopViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShopViewHolder, position: Int) {
        val shop = shops[position]
        val ctx = holder.itemView.context

        holder.name.text = shop.name
        holder.address.text = shop.address

        // Rating
        if (shop.rating != null) {
            holder.rating.visibility = View.VISIBLE
            holder.rating.text = "★ ${"%.1f".format(shop.rating)}"
        } else {
            holder.rating.visibility = View.GONE
        }

        // Open / closed badge
        when (shop.isOpen) {
            true -> {
                holder.openBadge.visibility = View.VISIBLE
                holder.openBadge.text = "Open"
                holder.openBadge.setTextColor(ctx.getColor(R.color.health_green))
            }
            false -> {
                holder.openBadge.visibility = View.VISIBLE
                holder.openBadge.text = "Closed"
                holder.openBadge.setTextColor(ctx.getColor(R.color.health_red))
            }
            null -> holder.openBadge.visibility = View.GONE
        }

        // Photo — load from Places if available, else show default
        if (!shop.photoReference.isNullOrEmpty()) {
            Glide.with(ctx)
                .load(photoUrlBuilder(shop.photoReference))
                .placeholder(R.drawable.default_shop)
                .error(R.drawable.default_shop)
                .centerCrop()
                .into(holder.photo)
        } else {
            holder.photo.setImageResource(R.drawable.default_shop)
        }
    }

    override fun getItemCount() = shops.size
}