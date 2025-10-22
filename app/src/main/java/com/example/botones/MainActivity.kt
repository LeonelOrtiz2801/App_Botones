package com.example.botones

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Asegúrate de que el layout se llame activity_main.xml

        // Inicializar todos los botones
        val btn1: Button = findViewById(R.id.btn1)
        val btn2: Button = findViewById(R.id.btn2)
        val btn3: Button = findViewById(R.id.btn3)
        val btn4: Button = findViewById(R.id.btn4)
        val btn5: Button = findViewById(R.id.btn5)
        val btn6: Button = findViewById(R.id.btn6)
        val btn7: Button = findViewById(R.id.btn7)
        val btn8: Button = findViewById(R.id.btn8)
        val btn9: Button = findViewById(R.id.btn9)
        val btn10: Button = findViewById(R.id.btn10)
        val btn11: Button = findViewById(R.id.btn11)
        val btn12: Button = findViewById(R.id.btn12)

        btn1.setOnClickListener {
            showToast("Botón 1")
        }

        btn2.setOnClickListener {
            showToast("Botón 2")
        }

        btn3.setOnClickListener {
            showToast("Botón 3")
        }

        btn4.setOnClickListener {
            showToast("Botón 4")
        }

        btn5.setOnClickListener {
            showToast("Botón 5")
        }

        btn6.setOnClickListener {
            showToast("Botón 6")
        }

        btn7.setOnClickListener {
            showToast("Botón 7")
        }

        btn8.setOnClickListener {
            showToast("Botón 8")
        }

        btn9.setOnClickListener {
            showToast("Botón 9")
        }

        btn10.setOnClickListener {
            showToast("Botón 10")
        }

        btn11.setOnClickListener {
            showToast("Botón 11")
        }

        btn12.setOnClickListener {
            showToast("Botón 12")
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}