package com.example.easyfind1

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.easyfind1.databinding.ActivityPrivateDetailsBinding

class Private_details : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityPrivateDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

      val  binding = ActivityPrivateDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val clgNm= intent.getStringExtra("college")
        val desc= intent.getStringExtra("desc")
        val image1= intent.getIntExtra("image1",0)

        binding.collegeName.setText(clgNm)
        binding.descclg.setText(desc)
        binding.aisect.setImageResource(image1)



    }
}