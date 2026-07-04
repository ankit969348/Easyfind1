package com.example.easyfind1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.easyfind1.databinding.ActivityPrivateDetailsBinding

class g_school_details : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gschool_details)
        val  binding = ActivityPrivateDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val clgNm= intent.getStringExtra("collegeName")
        val desc= intent.getStringExtra("desc")
        val image= intent.getIntExtra("image",0)
        binding.collegeName.setText(clgNm)
        binding.descclg.setText(desc)
        binding.school.setImageResource(image)


    }
}