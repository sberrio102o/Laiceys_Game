package com.example.lacy_game

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class refilldata1 : AppCompatActivity() {

    private lateinit var labelAnimalType: EditText
    private lateinit var labelAge: EditText
    private lateinit var labelAccessories: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.table_st_client)

        labelAnimalType = findViewById(R.id.label_animaltype)
        labelAge = findViewById(R.id.label_age)
        labelAccessories = findViewById(R.id.label_accessories)

        val imageButton1 = findViewById<ImageButton>(R.id.btn_play)
        imageButton1.setOnClickListener {
            val accText = labelAccessories.text.toString()

            if (accText.isNotEmpty()) {
                val intent = Intent(this, animal_stclient::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Debes escribir un accesorio para continuar", Toast.LENGTH_SHORT).show()
            }
        }

        val btnagregar = findViewById<ImageButton>(R.id.btn_agregar)
        btnagregar.setOnClickListener {
            val typeText = labelAnimalType.text.toString()
            val ageText = labelAge.text.toString()
            val accText = labelAccessories.text.toString()

            if (typeText.isNotEmpty() && ageText.isNotEmpty()) {
                enviarDatosAlServidor(typeText, ageText, accText)
            } else {
                Toast.makeText(this, "Por favor completa los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun enviarDatosAlServidor(animalType: String, age: String, accessories: String) {
        val url = "https://chantell-unciliated-discriminately.ngrok-free.dev/clientes/basededatos.php"
        val queue = Volley.newRequestQueue(this)

        val stringRequest = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener { response ->
                Toast.makeText(this, "Respuesta: $response", Toast.LENGTH_LONG).show()
                labelAnimalType.text.clear()
                labelAge.text.clear()
                labelAccessories.text.clear()
            },
            Response.ErrorListener { error ->
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        ) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
                params["animalType"] = animalType
                params["age"] = age
                params["accessories"] = accessories
                return params
            }
        }
        queue.add(stringRequest)
    }
}