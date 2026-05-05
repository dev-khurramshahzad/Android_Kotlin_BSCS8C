package com.khurramappstudio.bscs8c

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CalculatorActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val num1 : EditText = findViewById(R.id.txtN1)
        val num2 : EditText = findViewById(R.id.txtN2)
        val btnAdd : Button = findViewById(R.id.btnSum)
        val ans : TextView = findViewById(R.id.TVResult)

        btnAdd.setOnClickListener({
           try {
               val a =  num1.text.toString().toInt()
               val b =  num2.text.toString().toInt()
               val c = a+b
               ans.text = c.toString()
           }
           catch (e : Exception){
               Toast.makeText(this,"Something Went Wrong. Trace : ${e.message}", Toast.LENGTH_LONG).show()
           }
        })




    }
}