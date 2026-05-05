package com.khurramappstudio.bscs8c

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.delay

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        val email : TextView = findViewById(R.id.etEmail)
        val password = findViewById<TextView>(R.id.etPassword)
        val btn = findViewById<Button>(R.id.btnLogin)

        btn.setOnClickListener({

            if (email.text.isEmpty() || password.text.isEmpty()){

                email.setError("Email is Required")
                password.setError("Password is Required")

                email.requestFocus()
                Toast.makeText(this,"Please Enter Email and Password", Toast.LENGTH_SHORT).show()

            }
            else{
                if (email.text.toString() == "bscs8c@ucp.com" && password.text.toString()=="123")
                {
                    startActivity(Intent(this, CalculatorActivity3::class.java))
                }
                else{
                    Toast.makeText(this,"Incorrect Email or Password", Toast.LENGTH_SHORT).show()

                }

            }
        })


    }


}






