package com.example.easyfind1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.databinding.ActivityPrivateCollegeBinding
import com.example.easyfind1.p_adapter.CustomAdapter

class Private_college : AppCompatActivity() {

    private  val  p_college_name= arrayOf("Aisect", "Annada", "Inter science", "BA college")

    private  val image1 = arrayOf(R.drawable.aisect, R.drawable.annada, R.drawable.ineter,R.drawable.cambridge)


    private  val descriptionArr = arrayOf("Aisect details:- Contact Us\n" +
            "AISECT University City Campus :\n" +
            "Matwari Chowk ,Infront of Gandhi Maidan,\n" +
            "Hazaribag, Jharkhand\n" +
            "\n" +
            "AISECT University Campus :\n" +
            "Vill-Jonhiya, (Tarba-Kharba) P.O.- Mahesra,\n" +
            "P.S. - Daru, Distt : Hazaribag, Jharkhand\n" +
            "\n" +
            "Administrative Office Enquiry\n" +
            "\n" +
            " Phone (India) : +91-8252299990,\n" +
            "+91-840-488-4433\n" +
            "\n" +
            " E-mail : info@aisectuniversityjharkhand.ac.in ",


               "ANNADA DETAILS:- Annada College, Hazaribagh Jharkhand was established in the year 1979 as Private Educational Institute to provide higher education to build a career in the field of Management, Humanities and Science. " +
            "Annada College is approved by the reputed UGC, accredited by NAAC, and is affiliated with VBU, Hazaribagh. Management of Annada College, Hazaribagh is working under Mr. Om Prakash Sharma (Principal)" + "Annada College Hazaribagh Courses Offered 2023\n" +
            "Bachelor of Arts [B.A] {Hons.} - Full Time\n" +
            "Bachelor of Science [B.Sc] {Hons.} - Full Time\n" +
            "Bachelor of Computer Application [BCA] - Full Time\n" +
            "Bachelor of Commerce [B.Com] {Hons.} - Full Time\n" +
            "Bachelor of Business Administration [BBA] - Full Time\n" +
            "Certification - Full Time",


        "INTER SCIENCE DETAILS:- INTER SCIENCE COLLEGE HAZARIBAG is located in the area HAZARIBAGH of HAZARIBAGH. INTER SCIENCE COLLEGE HAZARIBAG is in the HAZARIBAG district of JHARKHAND state. pincode is 825301. " +
            "INTER SCIENCE COLLEGE HAZARIBAG HAZARIBAGH was establised in the year 2005. The management of INTER SCIENCE COLLEGE HAZARIBAG is Private Body.\n" +
            "\n" +
            "INTER SCIENCE COLLEGE HAZARIBAG is a Intermediate/Junior College school. The coeducation status of INTER SCIENCE COLLEGE HAZARIBAG is Co-educational. The medium of instruction in INTER SCIENCE COLLEGE HAZARIBAG is English"
              ,

        "BA DETAILS:- The job opportunities after the BA course depend on the specialization.\n\n Students can consider pursuing Civil Services, becoming a teacher, Content Writer and other relevant professions after completing graduation or can also pursue MBA or law." +
                " The average salary offered after a BA course depends on the BA Specialization.\n\n As per salary reports, BA Economics graduates earn INR 7 - 8 lakhs annually whereas BA English graduates earn INR 3 – 4 lakhs annually."
    )
    private val views= arrayOf(R.drawable.aisect,R.drawable.annada,R.drawable.ineter,R.drawable.priv)


    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityPrivateCollegeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrivateCollegeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setContentView(R.layout.activity_private_college)

        val recyclerview = findViewById<RecyclerView>(R.id.recycle1)
        val adprt =CustomAdapter(this, p_college_name, views,descriptionArr,image1)
        val gridManager = GridLayoutManager(this, 2)
        //  binding.recyclerview.layoutManager= LinearLayoutManager(this)
        recyclerview.layoutManager = gridManager

        recyclerview.adapter = adprt



    }
}