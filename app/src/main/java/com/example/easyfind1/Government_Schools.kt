package com.example.easyfind1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.databinding.ActivityGovernmentSchoolsBinding
import com.example.easyfind1.schoolAdapter.schoolAdapter

class Government_Schools : AppCompatActivity() {

    private  val college_name = arrayOf("Girl school", "zila+2", "st.Robert", "Hindu+2")

    private  val image = arrayOf(R.drawable.girl, R.drawable.zila, R.drawable.strobert,R.drawable.hindu)

    private  val descriptionArr = arrayOf("girl school details:- government college and is one of the constituents of the Vinoba Bhave University. The college was established in 1974.\n" +
            "Courses Offered: B.A., B.Com., BBA, B.Sc., BJMC, BTLP, BCA, B.Lib.Sc. and BMLT", "zila+2 details:- Former names\n" +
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
            "vbu.ac.in", "st.robert details:-", "Hindu+2 details:-")
    private val views= arrayOf(R.drawable.girl,R.drawable.zila,R.drawable.strobert,R.drawable.hindu)


    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityGovernmentSchoolsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGovernmentSchoolsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setContentView(R.layout.activity_government_schools)

        val recyclerview = findViewById<RecyclerView>(R.id.recycle2)
        val adprt = schoolAdapter(this, college_name, views,descriptionArr,image)
        val gridManager = GridLayoutManager(this, 2)
        //  binding.recyclerview.layoutManager= LinearLayoutManager(this)
        recyclerview.layoutManager = gridManager

        recyclerview.adapter = adprt


    }

}

