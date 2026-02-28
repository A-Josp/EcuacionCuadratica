package com.example.ecuacioncuadratica

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Referenciamos los elementos del XML
        val etA = findViewById<TextInputEditText>(R.id.etA)
        val etB = findViewById<TextInputEditText>(R.id.etB)
        val etC = findViewById<TextInputEditText>(R.id.etC)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvX1 = findViewById<TextView>(R.id.tvResultadoX1)
        val tvX2 = findViewById<TextView>(R.id.tvResultadoX2)

        // 2. Configuramos el evento del botón
        btnCalcular.setOnClickListener {
            val aStr = etA.text.toString()
            val bStr = etB.text.toString()
            val cStr = etC.text.toString()

            // Validación: Que los campos no estén vacíos
            if (aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty()) {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val a = aStr.toDouble()
            val b = bStr.toDouble()
            val c = cStr.toDouble()

            // Validación: 'a' no puede ser 0 en una ecuación cuadrática
            if (a == 0.0) {
                Toast.makeText(this, " 'a' no puede ser 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Cálculo del Discriminante (b² - 4ac)
            val discriminante = (b * b) - (4 * a * c)

            when {
                discriminante > 0 -> {
                    // Dos soluciones reales
                    val x1 = (-b + sqrt(discriminante)) / (2 * a)
                    val x2 = (-b - sqrt(discriminante)) / (2 * a)
                    tvX1.text = "X₁ = %.2f".format(x1)
                    tvX2.text = "X₂ = %.2f".format(x2)
                }
                discriminante == 0.0 -> {
                    // Una solución real (raíces iguales)
                    val x = -b / (2 * a)
                    tvX1.text = "X₁ = %.2f".format(x)
                    tvX2.text = "X₂ = %.2f (Raíz única)".format(x)
                }
                else -> {
                    // Soluciones complejas/imaginarias
                    tvX1.text = "X₁ = No hay solución real"
                    tvX2.text = "X₂ = (Raíces imaginarias)"
                }
            }
        }
    }
}
