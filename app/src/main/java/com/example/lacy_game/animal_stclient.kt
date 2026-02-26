package com.example.lacy_game

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class animal_stclient : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.animal_stclient)

            val imageButton2 = findViewById<ImageButton>(R.id.boton_play)
            imageButton2.setOnClickListener {
                val intent = Intent(this, nd_client::class.java)
                startActivity(intent)
            }
    }
}