package com.example.apptema3danielcazalilla
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val botonGuardar = findViewById<Button>(R.id.button)



        botonGuardar.setOnClickListener {
            val menu = Intent(this, Tienda::class.java)
            startActivity(menu)
        }
    }
}