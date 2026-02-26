package com.example.lacy_game

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class Entrace : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.entrace)

        val playButton = findViewById<ImageButton>(R.id.btn_playe)
        playButton.setOnClickListener {
            val intent = Intent(this, st_client::class.java)
            startActivity(intent)
        }
    }
}
