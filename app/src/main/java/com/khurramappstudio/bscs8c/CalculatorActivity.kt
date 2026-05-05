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

class CalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


           val n1 : EditText = findViewById(R.id.etNum1)
           val n2 : EditText = findViewById(R.id.etNum2)

           val result : TextView = findViewById(R.id.lblResult)

           val btnAdd : Button = findViewById(R.id.btnAdd)
           val btnSub : Button = findViewById(R.id.btnSub)
           val btnMul : Button = findViewById(R.id.btnMul)
           val btnDiv : Button = findViewById(R.id.btnDiv)


           btnAdd.setOnClickListener({
               try {
               val a = n1.text.toString().toInt()
               val b = n2.text.toString().toInt()
               val c= a+b;

               result.text = c.toString()



           }
            catch (e: Exception){
               Toast.makeText(this,"Something went wrong. Trace : ${e.message.toString()}", Toast.LENGTH_LONG).show()
           }

           })
           btnSub.setOnClickListener({
               val a = n1.text.toString().toInt()
               val b = n2.text.toString().toInt()
               val c= a-b;

               result.text = c.toString()

           })
           btnMul.setOnClickListener({
               val a = n1.text.toString().toInt()
               val b = n2.text.toString().toInt()
               val c= a*b;

               result.text = c.toString()

           })


    }
}