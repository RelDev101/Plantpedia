package com.plantpedia.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.plantpedia.app.data.PlantDataSource
import com.plantpedia.app.model.Plant
import com.plantpedia.app.ui.applySystemBarInsets

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        findViewById<View>(R.id.detail_root).applySystemBarInsets()

        val plantId = intent.getStringExtra(EXTRA_PLANT_ID)
        val plant = plantId?.let(PlantDataSource::findById)
        if (plant == null) {
            Toast.makeText(this, R.string.plant_not_found, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        bindPlant(plant)
        findViewById<ImageButton>(R.id.back_button).setOnClickListener { finish() }
        findViewById<View>(R.id.action_share).setOnClickListener { sharePlant(plant) }
    }

    private fun bindPlant(plant: Plant) {
        findViewById<ImageView>(R.id.detail_image).apply {
            setImageResource(plant.imageRes)
            contentDescription = plant.name
        }
        findViewById<TextView>(R.id.detail_name).text = plant.name
        findViewById<TextView>(R.id.detail_category).text = plant.category
        findViewById<TextView>(R.id.detail_description).text = plant.description
        findViewById<TextView>(R.id.detail_characteristics).text = plant.characteristics
        findViewById<TextView>(R.id.detail_benefits).text = plant.benefits
        findViewById<TextView>(R.id.detail_habitat).text = plant.habitat
        findViewById<TextView>(R.id.detail_care).text = plant.care
    }

    private fun sharePlant(plant: Plant) {
        val text = getString(
            R.string.share_template,
            plant.name,
            plant.category,
            plant.description,
            plant.benefits,
            plant.care
        )
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_subject, plant.name))
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_plant)))
    }

    companion object {
        const val EXTRA_PLANT_ID = "com.plantpedia.app.extra.PLANT_ID"
    }
}
