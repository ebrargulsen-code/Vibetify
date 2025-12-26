package com.example.vibetify

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class PlayerActivity : AppCompatActivity() {

    private var musicService: MusicService? = null
    private var isBound = false

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as MusicService.LocalBinder
            musicService = binder.getService()
            isBound = true
            sarkiyiBaslat(suankiSarkiIndeksi)
        }
        override fun onServiceDisconnected(name: ComponentName?) {
            isBound = false
        }
    }

    lateinit var seekBar: SeekBar
    lateinit var runnable: Runnable
    var handler = Handler(Looper.getMainLooper())

    var sarkiListesi = ArrayList<Sarki>()
    var suankiSarkiIndeksi = 0

    lateinit var txtBaslik: TextView
    lateinit var txtSarki: TextView
    lateinit var imgAlbum: ImageView
    lateinit var txtSozler: TextView
    lateinit var btnOynatDurdur: ImageButton
    lateinit var btnFavori: ImageButton

    lateinit var txtSureBaslangic: TextView
    lateinit var txtSureBitis: TextView
    lateinit var btnSozleriGoster: TextView
    lateinit var cardSozler: CardView
    lateinit var scrollSozler: ScrollView

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        val intentService = Intent(this, MusicService::class.java)
        startService(intentService)
        bindService(intentService, connection, Context.BIND_AUTO_CREATE)

        sharedPreferences = getSharedPreferences("Favoriler", Context.MODE_PRIVATE)

        val btnGeriDon = findViewById<ImageButton>(R.id.btnGeriDon)
        txtBaslik = findViewById(R.id.txtModBaslik)
        txtSarki = findViewById(R.id.txtSarkiIsmi)
        imgAlbum = findViewById(R.id.imgAlbumArt)
        txtSozler = findViewById(R.id.txtSozler)
        seekBar = findViewById(R.id.seekBarMuzik)
        btnOynatDurdur = findViewById(R.id.btnOynatDurdur)
        btnFavori = findViewById(R.id.btnFavori)
        val btnOnceki = findViewById<ImageButton>(R.id.btnOncekiSarki)
        val btnSonraki = findViewById<ImageButton>(R.id.btnSonrakiSarki)

        txtSureBaslangic = findViewById(R.id.txtSureBaslangic)
        txtSureBitis = findViewById(R.id.txtSureBitis)
        btnSozleriGoster = findViewById(R.id.btnSozleriGoster)
        cardSozler = findViewById(R.id.cardSozler)
        scrollSozler = findViewById(R.id.scrollSozler)

        btnGeriDon.setOnClickListener { finish() }

        val gelenMod = intent.getStringExtra("MOD_VERISI") ?: "mutlu"

        when(gelenMod) {
            "dalgin" -> txtBaslik.text = "DALGIN MODU"
            "mutlu" -> txtBaslik.text = "MUTLU MODU"
            "huzunlu" -> txtBaslik.text = "HÜZÜNLÜ MODU "
            "sakin" -> txtBaslik.text = "SAKİNLİK MODU"
            "odak" -> txtBaslik.text = "SADECE ODAK"
            "enerji" -> txtBaslik.text = "ENERJİ MODU"
            "favoriler" -> txtBaslik.text = "FAVORİLERİM"
            else -> txtBaslik.text = "VIBETIFY"
        }

        if (gelenMod == "favoriler") {
            val favoriSet = sharedPreferences.getStringSet("fav_list", HashSet()) ?: HashSet()
            val tumModlar = listOf("dalgin", "mutlu", "huzunlu", "sakin", "odak", "enerji")
            for (mod in tumModlar) {
                for (s in SarkiVerisi.getSarkiListesi(mod)) {
                    if (favoriSet.contains(s.sanatciVeIsim)) {
                        sarkiListesi.add(s)
                    }
                }
            }
            if(sarkiListesi.isEmpty()) Toast.makeText(this, "Henüz favori şarkın yok!", Toast.LENGTH_LONG).show()
        } else {
            sarkiListesi = SarkiVerisi.getSarkiListesi(gelenMod)
        }

        btnFavori.setOnClickListener {
            if (sarkiListesi.isEmpty()) return@setOnClickListener
            val sarki = sarkiListesi[suankiSarkiIndeksi]
            val favoriler = sharedPreferences.getStringSet("fav_list", HashSet())?.toMutableSet() ?: HashSet()

            if (favoriler.contains(sarki.sanatciVeIsim)) {
                favoriler.remove(sarki.sanatciVeIsim)
                btnFavori.setImageResource(android.R.drawable.btn_star_big_off)
                Toast.makeText(this, "Favorilerden Çıkarıldı", Toast.LENGTH_SHORT).show()
            } else {
                favoriler.add(sarki.sanatciVeIsim)
                btnFavori.setImageResource(android.R.drawable.btn_star_big_on)
                Toast.makeText(this, "Favorilere Eklendi! ❤️", Toast.LENGTH_SHORT).show()
            }
            sharedPreferences.edit().putStringSet("fav_list", favoriler).apply()
        }

        btnSozleriGoster.setOnClickListener {
            if (cardSozler.visibility == View.GONE) {
                cardSozler.visibility = View.VISIBLE
                btnSozleriGoster.text = "Şarkı Sözlerini Gizle"
            } else {
                cardSozler.visibility = View.GONE
                btnSozleriGoster.text = "Şarkı Sözlerini Göster"
            }
        }

        btnOynatDurdur.setOnClickListener {
            if (musicService?.isPlaying() == true) {
                musicService?.pause()
                btnOynatDurdur.setImageResource(android.R.drawable.ic_media_play)
            } else {
                musicService?.resume()
                btnOynatDurdur.setImageResource(android.R.drawable.ic_media_pause)
                playCycle()
            }
        }

        btnSonraki.setOnClickListener {
            if (sarkiListesi.isNotEmpty()) {
                suankiSarkiIndeksi++
                if (suankiSarkiIndeksi >= sarkiListesi.size) suankiSarkiIndeksi = 0
                sarkiyiBaslat(suankiSarkiIndeksi)
            }
        }

        btnOnceki.setOnClickListener {
            if (sarkiListesi.isNotEmpty()) {
                suankiSarkiIndeksi--
                if (suankiSarkiIndeksi < 0) suankiSarkiIndeksi = sarkiListesi.size - 1
                sarkiyiBaslat(suankiSarkiIndeksi)
            }
        }

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    musicService?.seekTo(progress)
                    txtSureBaslangic.text = sureyiFormatla(progress)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    fun sarkiyiBaslat(index: Int) {
        if (sarkiListesi.isEmpty() || musicService == null) return

        val sarki = sarkiListesi[index]

        txtSarki.text = sarki.sanatciVeIsim
        imgAlbum.setImageResource(sarki.resimId)
        txtSozler.text = sarki.sozler
        scrollSozler.scrollTo(0, 0)

        val favoriler = sharedPreferences.getStringSet("fav_list", HashSet())
        if (favoriler != null && favoriler.contains(sarki.sanatciVeIsim)) {
            btnFavori.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            btnFavori.setImageResource(android.R.drawable.btn_star_big_off)
        }

        musicService?.playSong(sarki)
        btnOynatDurdur.setImageResource(android.R.drawable.ic_media_pause)

        handler.postDelayed({
            val sure = musicService?.getDuration() ?: 0
            seekBar.max = sure
            txtSureBitis.text = sureyiFormatla(sure)
            playCycle()
        }, 500)
    }

    fun playCycle() {
        if (musicService == null) return
        val current = musicService!!.getCurrentPosition()
        seekBar.progress = current
        txtSureBaslangic.text = sureyiFormatla(current)

        if (musicService!!.isPlaying()) {
            runnable = Runnable { playCycle() }
            handler.postDelayed(runnable, 1000)
        }
    }

    fun sureyiFormatla(ms: Int): String {
        val dakika = (ms / 1000) / 60
        val saniye = (ms / 1000) % 60
        return String.format("%02d:%02d", dakika, saniye)
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isBound) {
            unbindService(connection)
            isBound = false
        }
        handler.removeCallbacks(runnable)
    }
}