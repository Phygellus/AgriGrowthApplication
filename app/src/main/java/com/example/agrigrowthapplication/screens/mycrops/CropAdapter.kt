package com.example.agrigrowthapplication.screens.mycrops

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Crop

class CropAdapter(
    private val crops: List<Crop>,
    private val onLongClick: (position: Int) -> Unit
) : RecyclerView.Adapter<CropAdapter.CropViewHolder>() {

    inner class CropViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imgCrop)
        val name: TextView = itemView.findViewById(R.id.txtCropName)
        val health: TextView = itemView.findViewById(R.id.txtCropHealth)
        val age: TextView = itemView.findViewById(R.id.txtCropAge)

        init {
            itemView.setOnLongClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_ID.toInt()) onLongClick(pos)
                true
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CropViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_crop, parent, false)
        return CropViewHolder(view)
    }
    override fun onBindViewHolder(holder: CropViewHolder, position: Int) {
        val crop = crops[position]
        holder.image.visibility = View.GONE
        holder.name.text = crop.name
        holder.age.text = "Age: ${crop.age} day(s)"
        holder.health.text = crop.health

        val healthColor = when (crop.health) {
            "Healthy"     -> holder.itemView.context.getColor(R.color.health_green)
            "Needs Water" -> holder.itemView.context.getColor(R.color.health_yellow)
            else          -> holder.itemView.context.getColor(R.color.health_red)
        }
        holder.health.setTextColor(healthColor)
    }

    override fun getItemCount() = crops.size
}
