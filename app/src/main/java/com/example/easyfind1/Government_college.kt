package com.example.easyfind1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.adapters.CollegeAdapter
import com.example.easyfind1.schoolAdapter.schoolAdapter

class Government_college : AppCompatActivity() {



    private  val college_name = arrayOf("Markham", "VBU", "Kb women's ", "St.columba's", "St.columba's", "St.columba's")
    private  val image = arrayOf(R.drawable.markham, R.drawable.vbuimage, R.drawable.kb,R.drawable.st,R.drawable.st,R.drawable.st)


    private  val descriptionArr = arrayOf("Markham College of Commerce, Hazaribagh, Jharkhand is a Government College which was established in 1974 and is one of the constituents of the Vinoba Bhave University. The College has been accredited by NAAC Grade B and scored 2.3 and has also been approved by UGC. \n" +
            "\n" +
            "The college provides courses like Bachelor of Arts (B.A) with 11 electives, Bachelor of Commerce (B.Com.) with 3 electives, Bachelor of Science (B.Sc.) with 5 electives, Bachelor of Business Administration (BBA), Bachelor of Journalism and Mass Communication (BJMC), Bachelor in Taxation Law and Practices (BTLP), Bachelor in Computer Application (BCA), Bachelor in Library and Science (B.Lib.Sc.), and Bachelors in Medical Laboratory Technology (BMLT).\n" +
            "\n" +
            "The college has a placement cell that invites different companies for campus recruitment for the students who are in their final year or semester. The placements are governed by the college’s placement guidelines.\n" +
            "\n" +
            "The college provides scholarships to all the students belonging to the Scheduled Castes, Scheduled Tribes, and Other Backward Castes as per the percentage decided by the Government of Jharkhand.\n" +
            "\n" +
            "All the admissions are being done through the chancellor portal.\n" +
            "\n" +
            "Markham College of Commerce, Hazaribagh, Jharkhand Highlights\n" +
            "Established | Institute Type\t1974 | Government\n" +
            "Affiliation\tOne of the constituents of the Vinoba Bhave University (VBU)\n" +
            "Courses Offered\tB.A., B.Com., BBA, B.Sc., BJMC, BTLP, BCA, B.Lib.Sc. and BMLT\n" +
            "NAAC Grading\tB\n" +
            "Facilities Available\tLibrary, Lecture Theaters, Multipurpose Hall\n" +
            "Official Website\thttps://markhamcollege.ac.in/ ",      "The university was previously called Ranchi University Vinoba Bhave University (VBU) is an official state-owned university that is public. It is more than three years old and is currently managed by its chancellor Draupadi Murmu as well as VC Mukul Narayan Deo. The campus is situated on the urban fringe of Hazaribagh. Additionally, the school has the approval of UGC. The university is also proud on its alumni base. So notable alumni at the university include those such as Bidhu Jha Subodha Kumar and B.S. Shay among others.\n" +
            "\n" +
            "This university's campus situated in the urban area in Haazari Bagh. The area was once portion of Bihar. The campus covers an adequate land mass. The campus is home to facilities like academic buildings, other academic buildings the library, sports facilities and more.\n" +
            "\n" +
            "Accreditation and Ranking\n" +
            "Vinoba Bhave University (VBU) has been approved by UGC.\n" +
            "\n" +
            "Ranking\n" +
            "Based on EduRank, Vinoda Bhave University is ranked first on the list in Hazaribagh as well as 278th overall in India.\n" +
            "\n" +
            "According to UniRank the university is ranked 433th in the nation.\n" +
            "\n" +
            "Based on the MHRD NIRF Ranking of 2017, Vinoba Bhave University has been ranked 149th in the list of other famous universities.\n" +
            "\n" +
            "Courses and Programs\n" +
            "The school offers courses at its own campus as well as through its colleges. Courses are offered at both the UG and levels. In addition, vocational courses are also offered at the university as well as its colleges. Courses are offered in the fields of humanities, Social Science, Science, Accounting and Commerce Teaching and Education and Arts, Law, Design as well as medicine and health Science. The most popular courses offered at the university include M.Com, M.Sc, M.A., B.Com, B.A, B.Sc, B.tech, and many more courses. There are also professional programs like MBA, MCA, and M.Ed.",
            " K.B. Women's College, Vinoba bhave university is a premier Institute," +
            " established in 2016. It is located in Hazaribagh," +
            " Jharkhand. A leading institute in the city offers 22 courses of Degree and Diploma in Full Time mode. K.B. Women's College, " +
            "Vinoba bhave university is a well-known institution for a range of 22 UG courses.\n\n K.B. Women's College," +
            " Vinoba bhave university also has been accredited with Grade B++ by NAAC and it’s a public institute. When it comes to choosing a good Institute for higher learning," +
            " K.B. Women's College, Vinoba bhave university comes to mind.\n\n Student has the option to choose courses like UG Diploma, B.Com, B.FTech, B.Sc., BCA, B.A." +
            " with stream of Arts ( Fine / Visual / Performing ), Medicine & Health Sciences, Accounting & Commerce, Design, Science, IT & Software and" +
            " Humanities & Social Sciences Institute provides opportunity to students to gain proficiency & expertise in the specialization of Medical Laboratory Technology," +
            " Botany, Biochemistry, Clinical Nurition Foods & Sciences, Mathematics, Physics, Zoology, English, Hindi, Home Science.\n\n Institute offers this course with intake of 5355 candidates.",
            " St. Columba’s College was founded in 1899 and in 1992 it was made a constituent unit of Vinoba Bhave University, Hazaribag, Jharkhand. \n\n The college is located in Hazaribagh, Jharkhand.\n\n" +
                " The college offers 3-year BCA, B.Sc, and BA (General and Honors) courses."
                    +
                    "Contact Us\n\n" +
                    "Heranganj, NH 33, Ranchi Patna Road, Hazaribag, 825302 Jharkhand, India.+91 6546222197\n\n" +
                    "+91 6546223227info@stcchzb.ac.in")


    private val views= arrayOf(R.drawable.markham,R.drawable.vbuimage,R.drawable.kb,R.drawable.st,R.drawable.st,R.drawable.st)

    private lateinit var appBarConfiguration: AppBarConfiguration





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_government_college)
        val recyclerview = findViewById<RecyclerView>(R.id.recycle)
        val adprt = CollegeAdapter(this, college_name, views,descriptionArr,image)
        val gridManager = GridLayoutManager(this, 2)
        //  binding.recyclerview.layoutManager= LinearLayoutManager(this)
        recyclerview.layoutManager = gridManager

        recyclerview.adapter = adprt


    }

}