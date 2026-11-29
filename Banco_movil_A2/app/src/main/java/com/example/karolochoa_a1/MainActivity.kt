package com.example.karolochoa_a1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.TranslateAnimation
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import android.view.animation.Animation


class MainActivity : AppCompatActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            setContentView(R.layout.activity_main)

            val logo = findViewById<ImageView>(R.id.imageView)
            val subir = TranslateAnimation(
                Animation.RELATIVE_TO_PARENT, 0f,
                Animation.RELATIVE_TO_PARENT, 0f,
                Animation.RELATIVE_TO_PARENT, 0.6f,
                Animation.RELATIVE_TO_PARENT, 0f
            )
            subir.duration = 1800
            logo.startAnimation(subir)

            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, Login::class.java)
                startActivity(intent)
                finish()
            }, 2000)
        }
    }


