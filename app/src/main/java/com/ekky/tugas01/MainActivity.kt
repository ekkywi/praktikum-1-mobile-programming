package com.ekky.tugas01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val popularAppsList = listOf(
            AppItem(R.string.app_mobile_legend, R.drawable.mobile_legend),
            AppItem(R.string.delta_force, R.drawable.delta_force),
            AppItem(R.string.racing_master, R.drawable.racing_master),
            AppItem(R.string.efootball, R.drawable.efootball),
            AppItem(R.string.pubg, R.drawable.pubg)

        )

        val newAppsList = listOf(
            AppItem(R.string.app_tiktok, R.drawable.tiktok),
            AppItem(R.string.app_whatsapp, R.drawable.whatsapp),
            AppItem(R.string.app_dana, R.drawable.dana),
            AppItem(R.string.app_instagram, R.drawable.instagram),
            AppItem(R.string.app_telegram, R.drawable.telegram)
        )

        val rvPopular: RecyclerView = findViewById(R.id.rv_popular_apps)
        rvPopular.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvPopular.adapter = AppAdapter(popularAppsList)

        val rvNew: RecyclerView = findViewById(R.id.rv_new_apps)
        rvNew.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvNew.adapter = AppAdapter(newAppsList)
    }
}