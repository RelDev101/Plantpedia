package com.plantpedia.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.plantpedia.app.R
import com.plantpedia.app.model.Plant

class PlantAdapter(
    private val plants: List<Plant>,
    private val onPlantClick: (Plant) -> Unit
) : RecyclerView.Adapter<PlantAdapter.PlantViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_plant, parent, false)
        return PlantViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlantViewHolder, position: Int) {
        holder.bind(plants[position], onPlantClick)
    }

    override fun getItemCount(): Int = plants.size

    class PlantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.plant_image)
        private val name: TextView = itemView.findViewById(R.id.plant_name)
        private val category: TextView = itemView.findViewById(R.id.plant_category)
        private val summary: TextView = itemView.findViewById(R.id.plant_summary)

        fun bind(plant: Plant, onClick: (Plant) -> Unit) {
            image.setImageResource(plant.imageRes)
            image.contentDescription = plant.name
            name.text = plant.name
            category.text = plant.category
            summary.text = plant.summary
            itemView.setOnClickListener { onClick(plant) }
        }
    }
}
