package com.example.easyfind1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.databinding.ActivityPrivateSchoolsBinding
import com.example.easyfind1.p_school_Adapter.privateschoolAdapter

class Private_schools : AppCompatActivity() {



    private  val  college_name= arrayOf("mount carmel", "mount egmount", " holly cross", "DAV school")

    private  val image = arrayOf(R.drawable.mount, R.drawable.egmount, R.drawable.holly,R.drawable.dav)

    private  val descriptionArr = arrayOf("Aisect details:- private college and is one of the constituents of the Vinoba Bhave University. The college was established in 1974.\n" +
            "Courses Offered: B.A., B.Com., BBA, B.Sc., BJMC, BTLP, BCA, B.Lib.Sc. and BMLT", "VBU details:- Former names\n" +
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
            "vbu.ac.in", "Annada details:-", "Inter science details:-")
    private val views= arrayOf(R.drawable.mount,R.drawable.egmount,R.drawable.holly,R.drawable.dav)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_private_schools)
        val binding=ActivityPrivateSchoolsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val recyclerview = findViewById<RecyclerView>(R.id.recycle3)
        val adprt = privateschoolAdapter(this, college_name, views,descriptionArr,image)
        val gridManager = GridLayoutManager(this, 2)
        //  binding.recyclerview.layoutManager= LinearLayoutManager(this)
        recyclerview.layoutManager = gridManager

        recyclerview.adapter = adprt



    }
}