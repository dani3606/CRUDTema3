package com.example.apptema3danielcazalilla

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddCocheActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_coche)

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            val titulo = findViewById<EditText>(R.id.etTitulo).text.toString()
            val descripcion = findViewById<EditText>(R.id.etDescripcion).text.toString()
            val imagen = findViewById<EditText>(R.id.etImagen).text.toString()

            if (titulo.isBlank() || descripcion.isBlank() || imagen.isBlank()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent()
            intent.putExtra("titulo", titulo)
            intent.putExtra("descripcion", descripcion)
            intent.putExtra("imagen", imagen)

            setResult(RESULT_OK, intent)
            finish()
        }
    }
}
