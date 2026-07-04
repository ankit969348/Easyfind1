package com.example.easyfind1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import com.example.easyfind1.databinding.ActivityCollegeBinding

class college : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityCollegeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCollegeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.government.setOnClickListener {

            var college = Intent(this@college, Government_college::class.java)
            startActivity(college)
        }

        binding.privateCollege.setOnClickListener{
            var p_college = Intent(this@college,Private_college::class.java)
            startActivity(p_college)
        }


    }
}