package com.plantpedia.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.plantpedia.app.ui.applySystemBarInsets

class AboutActivity : AppCompatActivity() {
    private data class Member(val name: String, val nim: String, val imageRes: Int)

    // Ganti nama/NIM dan drawable placeholder setelah data anggota tersedia.
    private val members = listOf(
        Member("Farrel Alfarrasi Haer", "NIM: 241351145", R.drawable.member_placeholder),
        Member("Moch Nabil Gunawan", "NIM: 241351134", R.drawable.member_placeholder)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)
        findViewById<View>(R.id.about_root).applySystemBarInsets()
        findViewById<ImageButton>(R.id.back_button).setOnClickListener { finish() }

        val container = findViewById<LinearLayout>(R.id.member_list)
        members.forEach { member ->
            val item = LayoutInflater.from(this).inflate(R.layout.item_member, container, false)
            item.findViewById<ImageView>(R.id.member_image).apply {
                setImageResource(member.imageRes)
                contentDescription = member.name
            }
            item.findViewById<TextView>(R.id.member_name).text = member.name
            item.findViewById<TextView>(R.id.member_nim).text = member.nim
            container.addView(item)
        }
    }
}
