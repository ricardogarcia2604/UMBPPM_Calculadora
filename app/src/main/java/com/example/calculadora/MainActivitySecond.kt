package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivitySecond : AppCompatActivity() {

    private lateinit var resultado: TextView
    private var numero1: Double = 0.0
    private var operacion: String = ""
    private var nuevoNumero = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculadora_complex)

        resultado = findViewById(R.id.textResultado)

        // Botones numéricos
        val botonesNumeros = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in botonesNumeros) {
            val boton = findViewById<Button>(id)
            boton.setOnClickListener {
                agregarNumero(boton.text.toString())
            }
        }

        // Botones de operación
        findViewById<Button>(R.id.btnSumar).setOnClickListener { seleccionarOperacion("+") }
        findViewById<Button>(R.id.btnRestar).setOnClickListener { seleccionarOperacion("-") }
        findViewById<Button>(R.id.btnMultiplicar).setOnClickListener { seleccionarOperacion("*") }
        findViewById<Button>(R.id.btnDividir).setOnClickListener { seleccionarOperacion("/") }

        // Botón igual
        findViewById<Button>(R.id.btnIgual).setOnClickListener {
            calcularResultado()
        }

        // Botón limpiar
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            limpiar()
        }
    }
    private fun agregarNumero(numero: String) {

        if (nuevoNumero) {
            resultado.text = numero
            nuevoNumero = false
        } else {
            resultado.append(numero)
        }
    }
    private fun seleccionarOperacion(op: String) {

        numero1 = resultado.text.toString().toDouble()
        operacion = op
        nuevoNumero = true
    }

    private fun calcularResultado() {

        val numero2 = resultado.text.toString().toDouble()
        var resultadoFinal = 0.0

        when (operacion) {
            "+" -> resultadoFinal = numero1 + numero2
            "-" -> resultadoFinal = numero1 - numero2
            "*" -> resultadoFinal = numero1 * numero2
            "/" -> resultadoFinal = numero1 / numero2
        }

        resultado.text = resultadoFinal.toString()
        nuevoNumero = true
    }

    private fun limpiar() {

        resultado.text = "0"
        numero1 = 0.0
        operacion = ""
        nuevoNumero = true
    }
}
