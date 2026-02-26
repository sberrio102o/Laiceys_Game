package com.example.lacy_game

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class animalndclient : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.animal_ndclient)

        val imageButton2 = findViewById<ImageButton>(R.id.btn_play2)
        imageButton2.setOnClickListener {
            val intent = Intent(this, Final::class.java)
            startActivity(intent)
        }
    }

}