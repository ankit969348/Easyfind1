package com.example.easyfind1

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.InstituteAdapter.InstituteAdapter
import com.example.easyfind1.databinding.ActivityInstitutesBinding

class Institutes : AppCompatActivity() {

    private  val  college_name= arrayOf("Talent Hunt", "tit", "cambridge", "skills")
    private  val descriptionArr = arrayOf("Talent Hunt details:- private college and is one of the constituents of the Vinoba Bhave University. The college was established in 1974.\n" +
            "Courses Offered: B.A., B.Com., BBA, B.Sc., BJMC, BTLP, BCA, B.Lib.Sc. and BMLT", "tit details:- Former names\n" +
            "Ranchi University\n" +
            "Motto\n" +
            "Jeewanam Satya Sodhanam\n" +
            "Type\n" +
            "Public\n" +
            "Established\n" +
            "1992 (31 years ago)\n" +
            "Founder\n" +
            "Lalu Prasad Yadav\n" +
            "Chancellor\n" +
            "Ramesh Bais\n" +
            "Vice-Chancellor\n" +
            "Mukul Narayan Deo\n" +
            "Location\n" +
            "Hazaribagh, Jharkhand, India\n" +
            "24.0221887°N 85.3705909°E\n" +
            "Campus\n" +
            "Urban\n" +
            "Affiliations\n" +
            "UGC\n" +
            "Website\n" +
            "vbu.ac.in", "cambridge details:-", " skills details:-")
    private val views= arrayOf(R.drawable.talent,R.drawable.tit,R.drawable.cambridge,R.drawable.skills)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_institutes)
        val binding= ActivityInstitutesBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val recyclerview = findViewById<RecyclerView>(R.id.recycle4)
        val adprt = InstituteAdapter(this, college_name, views,descriptionArr)
        val gridManager = GridLayoutManager(this, 2)
        //  binding.recyclerview.layoutManager= LinearLayoutManager(this)
        recyclerview.layoutManager = gridManager

        recyclerview.adapter = adprt



    }
}
