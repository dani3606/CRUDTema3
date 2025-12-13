package com.example.apptema3danielcazalilla

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class EditCocheActivity : AppCompatActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var etImagen: EditText
    private var pos: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_coche)

        etTitulo = findViewById(R.id.etTitulo)
        etDescripcion = findViewById(R.id.etDescripcion)
        etImagen = findViewById(R.id.etImagen)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        // Obtener datos del intent
        pos = intent.getIntExtra("pos", -1)
        etTitulo.setText(intent.getStringExtra("titulo"))
        etDescripcion.setText(intent.getStringExtra("descripcion"))
        etImagen.setText(intent.getStringExtra("imagen"))

        btnGuardar.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra("pos", pos)
                putExtra("titulo", etTitulo.text.toString())
                putExtra("descripcion", etDescripcion.text.toString())
                putExtra("imagen", etImagen.text.toString())
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
