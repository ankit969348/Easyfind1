package com.example.easyfind1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class forget : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forget)


        var next= findViewById<Button>(R.id.next)

        next.setOnClickListener {


            var next= Intent(this,set_otp::class.java)
            startActivity(next)
        }
    }
}