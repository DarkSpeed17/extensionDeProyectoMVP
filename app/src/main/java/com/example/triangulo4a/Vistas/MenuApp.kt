package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4a.R
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner

class MenuApp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_app)

        val spinner: Spinner= findViewById<Spinner>(R.id.spnSelect)
        val btnIr=findViewById<Button>(R.id.btnIr)

        val opciones=arrayOf("Triangulo", "Rectangulo","Trapecio", "Circulo")
        val adaptador= ArrayAdapter(this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            opciones)
        adaptador.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        spinner.adapter=adaptador

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnIr.setOnClickListener {
            when(spinner.selectedItem.toString()){
                "Triangulo"-> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }
                "Rectangulo"->{
                    val intent = Intent(this, VistaRectangulo::class.java)
                    startActivity(intent)
                }
                "Trapecio"->{
                    val intent = Intent(this, VistaTrapecio::class.java)
                    startActivity(intent)
                }
                "Circulo"->{
                    val intent = Intent(this, VistaCirculo::class.java)
                    startActivity(intent)
                }
            }
        }
    }
}