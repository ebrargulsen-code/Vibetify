package com.example.vibetify

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnDalgin = findViewById<Button>(R.id.btnDalgin)
        val btnMutlu = findViewById<Button>(R.id.btnMutlu)
        val btnHuzunlu = findViewById<Button>(R.id.btnHuzunlu)
        val btnSakin = findViewById<Button>(R.id.btnSakin)
        val btnOdak = findViewById<Button>(R.id.btnOdak)
        val btnEnerji = findViewById<Button>(R.id.btnEnerji)
        val btnFavorilerim = findViewById<Button>(R.id.btnFavorilerim)

        // MÜZİĞİ KAPAT
        val btnServisiDurdur = findViewById<Button>(R.id.btnServisiDurdur)

        btnDalgin.setOnClickListener { sayfayiAc("dalgin") }
        btnMutlu.setOnClickListener { sayfayiAc("mutlu") }
        btnHuzunlu.setOnClickListener { sayfayiAc("huzunlu") }
        btnSakin.setOnClickListener { sayfayiAc("sakin") }
        btnOdak.setOnClickListener { sayfayiAc("odak") }
        btnEnerji.setOnClickListener { sayfayiAc("enerji") }

        btnFavorilerim.setOnClickListener { sayfayiAc("favoriler") }

        btnServisiDurdur.setOnClickListener {
            val intent = Intent(this, MusicService::class.java)
            stopService(intent)
        }
    }

    fun sayfayiAc(mod: String) {
        val intent = Intent(this, PlayerActivity::class.java)
        intent.putExtra("MOD_VERISI", mod)
        startActivity(intent)
    }
}