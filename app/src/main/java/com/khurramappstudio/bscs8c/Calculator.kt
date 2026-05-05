package com.khurramappstudio.bscs8c

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Calculator : AppCompatActivity() {

    lateinit var num1: EditText
    lateinit var num2: EditText
    lateinit var ResultTxt: TextView
    lateinit var btn1: Button
    lateinit var btn2: Button

    lateinit var listV: ListView

    var History = mutableListOf<String>();
    lateinit  var adoptor : ArrayAdapter<String>



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }

       try {


           listV = findViewById(R.id.ListViewHistory)
           adoptor = ArrayAdapter(this, android.R.layout.simple_list_item_1,History)
           listV.adapter = adoptor


           num1 = findViewById(R.id.editTextNumberSigned)
           num2 = findViewById(R.id.editTextNumberSigned2)
           ResultTxt = findViewById(R.id.textViewResult)

           btn1 = findViewById(R.id.button)
           btn2 = findViewById(R.id.button2)

           btn1.setOnClickListener({
               add()
           })
       }
       catch (e: Exception){
           Toast.makeText(this,"Something went Wrong : ${e.message.toString()}", Toast.LENGTH_LONG).show()
       }
    }

    fun add(){

        ResultTxt.text = (num1.text.toString().toInt()+num1.text.toString().toInt()).toString()
        History.add("${num1.text} + ${num2.text} = ${ResultTxt.text}")

        adoptor.notifyDataSetChanged()
    }
}
