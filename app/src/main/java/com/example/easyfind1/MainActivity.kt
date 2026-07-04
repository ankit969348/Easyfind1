package com.example.easyfind1

import android.accounts.Account
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import com.example.easyfind1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    lateinit var actionBarDrawerToggle: ActionBarDrawerToggle


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var binding: ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val seaching= resources.getStringArray(R.array.search)

        val adaptr= ArrayAdapter(this,
            android.R.layout.simple_spinner_item, seaching)
        binding.spinner.adapter= adaptr

        binding.offer.setOnClickListener {

            var offer = Intent(this@MainActivity, offer::class.java)
            startActivity(offer)
        }

        binding.collegeImage.setOnClickListener {
           var college = Intent(this@MainActivity, college::class.java)
            startActivity(college)
        }

        binding.schoolImage.setOnClickListener {

            var school = Intent(this@MainActivity, school::class.java)
            startActivity(school)
        }

        binding.instituteImage.setOnClickListener {

            var institute = Intent(this@MainActivity, institute::class.java)
            startActivity(institute)
        }

        binding.seach.setOnClickListener {

            var seach = Intent(this@MainActivity, search::class.java)
            startActivity(seach)
        }

        binding.schoolImage.setOnClickListener {

            val schools = Intent(this@MainActivity, schools::class.java)
            startActivity(schools)
        }

        binding.instituteImage.setOnClickListener {

            val institutes = Intent(this@MainActivity, Institutes::class.java)
            startActivity(institutes)
        }

        binding.lodgeimage.setOnClickListener {

            val lodges = Intent(this@MainActivity, lodges::class.java)
            startActivity(lodges)
        }






            drawerLayout = findViewById(R.id.my_drawer_layout)
            actionBarDrawerToggle = ActionBarDrawerToggle(this, drawerLayout, R.string.nav_open, R.string.nav_close)
            drawerLayout.addDrawerListener(actionBarDrawerToggle)
            actionBarDrawerToggle.syncState()

            // to make the Navigation drawer icon always appear on the action bar
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        }

        override fun onOptionsItemSelected(item: MenuItem): Boolean {
            return if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
                true
            } else super.onOptionsItemSelected(item)
        }
    }

