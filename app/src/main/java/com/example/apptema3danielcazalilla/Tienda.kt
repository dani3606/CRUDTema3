package com.example.apptema3danielcazalilla

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Tienda : AppCompatActivity() {

    private lateinit var adapter: MyAdapter
    private val lista = mutableListOf<Coche>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tienda)

        lista.addAll(
            listOf(
                Coche("MCLAREN P1","EL HÍBRIDO DEFINITIVO: Potencia de Fórmula 1 combinada con tecnología híbrida de vanguardia.","https://images7.alphacoders.com/494/thumb-1920-494661.jpg"),
                Coche("MCLAREN 720S","EL SUPERCAR MODERNO: Diseño futurista y prestaciones que desafían los límites de la velocidad.","https://mclaren-web.s3.eu-west-2.amazonaws.com/1952/mclaren-world-of-mclaren-wallpapers-720s-gallery-2.jpg"),
                Coche("MCLAREN SENNA","EL MÁS RÁPIDO: Ingeniería extrema y aerodinámica impecable para alcanzar la perfección en pista.","data:image/jpeg;base64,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")
            )
        )

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = MyAdapter(lista, this)
        recycler.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            val intent = Intent(this, AddCocheActivity::class.java)
            startActivityForResult(intent, 100)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode != RESULT_OK || data == null) return

        when (requestCode) {
            100 -> { // Agregar
                val coche = Coche(
                    data.getStringExtra("titulo")!!,
                    data.getStringExtra("descripcion")!!,
                    data.getStringExtra("imagen")!!
                )
                lista.add(coche)
                adapter.notifyItemInserted(lista.size - 1)
            }

            200 -> { // Editar
                val pos = data.getIntExtra("pos", -1)
                if (pos != -1) {
                    lista[pos] = Coche(
                        data.getStringExtra("titulo")!!,
                        data.getStringExtra("descripcion")!!,
                        data.getStringExtra("imagen")!!
                    )
                    adapter.notifyItemChanged(pos)
                }
            }
        }
    }
}
