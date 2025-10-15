package com.example.pizzaapps_2572

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    companion object{
        var name = "Fulan"
        var email = "fulan@gmail.com"
        var password = "admin123"
        var level = "Admin"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //login validation -> if true call activity Account
        val txtUsername = findViewById<EditText>(R.id.Username)
        val txtPassword = findViewById<EditText>(R.id.Password)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            if(txtUsername.text.toString().equals(name) &&
                txtPassword.text.toString().equals(password)){
                val intent = Intent(this, AccountActivity::class.java)
                startActivity(intent)
            } else{
                Toast.makeText(this, "Login Gagal, Cek Email / Password Anda",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}