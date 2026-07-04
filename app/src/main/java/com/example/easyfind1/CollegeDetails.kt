package com.example.easyfind1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import com.example.easyfind1.databinding.ActivityMarkhamBinding

class CollegeDetails : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMarkhamBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val binding = ActivityMarkhamBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val clgNm= intent.getStringExtra("collegeName")
        val desc= intent.getStringExtra("desc")
        val image= intent.getIntExtra("image",0)

        binding.collegeName.setText(clgNm)
        binding.descclg.setText(desc)
        binding.markhamlogo.setImageResource(image)


    }
}