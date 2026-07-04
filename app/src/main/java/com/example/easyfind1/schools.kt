package com.example.easyfind1

import android.content.Intent
import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.easyfind1.databinding.ActivitySchoolsBinding

class schools : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivitySchoolsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

     val   binding = ActivitySchoolsBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.governmentSchools.setOnClickListener {

            val G_schools = Intent(this@schools, Government_Schools::class.java)
            startActivity(G_schools)
        }

            binding.privateschools.setOnClickListener {

                val p_schools = Intent(this@schools, Private_schools::class.java)
                startActivity(p_schools)
            }
        }
    }

