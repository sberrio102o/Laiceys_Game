package com.example.lacy_game

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class nd_client  : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nd_client)

        val imageButton2 = findViewById<ImageButton>(R.id.btn_play)
        imageButton2.setOnClickListener {
            val intent = Intent(this, refilldata2::class.java)//ir a refilldata1 (login)
            startActivity(intent)
        }
    }


}