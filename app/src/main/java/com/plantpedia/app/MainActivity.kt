package com.plantpedia.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.plantpedia.app.adapter.PlantAdapter
import com.plantpedia.app.data.PlantDataSource
import com.plantpedia.app.ui.applySystemBarInsets

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<View>(R.id.main).applySystemBarInsets()

        findViewById<RecyclerView>(R.id.plant_list).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = PlantAdapter(PlantDataSource.plants) { plant ->
                startActivity(
                    Intent(this@MainActivity, DetailActivity::class.java)
                        .putExtra(DetailActivity.EXTRA_PLANT_ID, plant.id)
                )
            }
            setHasFixedSize(true)
        }

        findViewById<View>(R.id.about_page).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }
}
