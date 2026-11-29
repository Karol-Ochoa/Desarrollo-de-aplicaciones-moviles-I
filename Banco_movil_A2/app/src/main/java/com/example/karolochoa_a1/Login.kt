package com.example.karolochoa_a1

import android.content.Context
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val Saludo = findViewById<TextView>(R.id.Saludo)
        val Correo = findViewById<EditText>(R.id.Correo)
        val Contrasena = findViewById<EditText>(R.id.Contrasena)
        val btnRegistrarse = findViewById<Button>(R.id.btnRegistrarse)
        val btnIniciar = findViewById<Button>(R.id.btnIniciar)

        Saludo.text = obtenerSaludo()
            val prefs = getSharedPreferences("UsuariosBanco", Context.MODE_PRIVATE)

        btnRegistrarse.setOnClickListener {
            val correo = Correo.text.toString().trim()
            val contrasena = Contrasena.text.toString()

            if (!CorreonoValido(correo)) {
                mostrarModal(
                    "ADVERTENCIA",
                    "CORREO NO VALIDO, DEBE TENER ESTRUCTURA DE CORREO ELECTRONICO"
                )
            } else if (!ContrasenanoValida(contrasena)) {
                mostrarModal(
                    "ADVERTENCIA",
                    "LA CONTRASEÑA DEBE CONTENER AL MENOS UNA MAYUSCULA, UNA MINUSCULA, UN CARACTER ESPECIAL Y UN NUMERO"
                )
            } else {
                prefs.edit()
                    .putString("correo_registrado", correo)
                    .putString("contrasena_registrada", contrasena)
                    .apply()

                mostrarModal(
                    "REGISTRO EXITOSO",
                    "Usuario registrado correctamente. Ahora puede iniciar sesión."
                )
            }
        }

        btnIniciar.setOnClickListener {
            val correo = Correo.text.toString().trim()
            val contrasena = Contrasena.text.toString()

            val correoGuardado = prefs.getString("correo_registrado", null)
            val contrasenaGuardada = prefs.getString("contrasena_registrada", null)

            if (correoGuardado == null || correo != correoGuardado) {
                mostrarModal(
                    "ADVERTENCIA",
                    "CORREO NO ENCONTRADO, INTENTE NUEVAMENTE"
                )
            } else if (contrasena != contrasenaGuardada) {
                mostrarModal(
                    "ADVERTENCIA",
                    "CONTRASEÑA INCORRECTA, INTENTE NUEVAMENTE"
                )
            } else {
                mostrarModal(
                    "INGRESÓ",
                    "Entró - ¡Bienvenido!"
                )
            }
        }
    }

    private fun obtenerSaludo(): String {
        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hora) {
            in 5..11 -> "¡Buenos días!"
            in 12..18 -> "¡Buenas tardes!"
            else -> "¡Buenas noches!"
        }
    }

    private fun CorreonoValido(correo: String): Boolean {
        return correo.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(correo).matches()
    }
    private fun ContrasenanoValida(contrasena: String): Boolean {
        val regex = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$")
        return regex.matches(contrasena)
    }
    private fun mostrarModal(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("ACEPTAR") { dialog, _ -> dialog.dismiss() }
            .setNegativeButton("CANCELAR") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
