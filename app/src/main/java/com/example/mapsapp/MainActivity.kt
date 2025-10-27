package com.example.mapsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lugares = mapOf(
            "Parque Central" to Pair(19.4326, -99.1332),
            "Museo de Arte" to Pair(19.4260, -99.1677),
            "Plaza Principal" to Pair(19.4350, -99.1400),
            "Estadio Local" to Pair(19.4043, -99.1516)
        )

        findViewById<Button>(R.id.btnLugar1).setOnClickListener { abrirMapa("Parque Central", lugares["Parque Central"]!!) }
        findViewById<Button>(R.id.btnLugar2).setOnClickListener { abrirMapa("Museo de Arte", lugares["Museo de Arte"]!!) }
        findViewById<Button>(R.id.btnLugar3).setOnClickListener { abrirMapa("Plaza Principal", lugares["Plaza Principal"]!!) }
        findViewById<Button>(R.id.btnLugar4).setOnClickListener { abrirMapa("Estadio Local", lugares["Estadio Local"]!!) }
    }

    private fun abrirMapa(nombre: String, coords: Pair<Double, Double>) {
        val intent = Intent(this, MapActivity::class.java)
        intent.putExtra("nombre", nombre)
        intent.putExtra("lat", coords.first)
        intent.putExtra("lng", coords.second)
        startActivity(intent)
    }
}
