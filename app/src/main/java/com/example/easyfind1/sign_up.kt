package com.example.easyfind1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.easyfind1.databinding.ActivitySignUpBinding
import com.example.easyfind1.db.DBHelper
import com.google.firebase.auth.FirebaseAuth

class sign_up : AppCompatActivity() {
    //
    private lateinit var binding: ActivitySignUpBinding
    private lateinit var firebaseAuth: FirebaseAuth
//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val dbHelper = DBHelper(this)

        val signup_btn = findViewById<Button>(R.id.signup_btn)

        signup_btn.setOnClickListener {

            val username = binding.username.text.toString()
            val mobile = binding.mobile.text.toString()
            val email = binding.email.text.toString()
            val CreatePassword = binding.CreatePassword.text.toString()

            if (username.isNotEmpty() && mobile.isNotEmpty() && email.isNotEmpty() && CreatePassword.isNotEmpty()) {


                val result = dbHelper.addUser(username, mobile, CreatePassword)
                if (result > -1) {
                    Toast.makeText(this, "User Registered Successfully", Toast.LENGTH_SHORT).show()
                    onBackPressed()
                } else {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show()
                }

            }
        }


        val txtAlready = findViewById<TextView>(R.id.txtAlready)
        txtAlready.setOnClickListener {

            var txtAlready = Intent(this@sign_up, sign_in::class.java)
            startActivity(txtAlready)
        }

    }
}

//       databasehHelper = databasehelper(this)
//        binding.signupBtn.setOnClickListener {
//            val registerusername = binding.username.text.toString()
//            val registeremail = binding.mobile.text.toString()
//            val registermobile = binding.email.text.toString()
//            val registerpasssword = binding.CreatePassword.text.toString()
//            // registerDatabase(registername, registeremail, registerphone, registeraddress, registerstate, registerpasssword)
//            signupDatabase(registerusername, registeremail, registermobile, registerpasssword)
//        }
////        binding.loginRedirect.setOnClickListener {
////            val intent = Intent(this, LoginActivity::class.java)
////            startActivity(intent)
////            finish()
//        }
//    }
//
//
//
//
//
//    private fun signupDatabase(
//        username: String,
//        email: String,
//        mobile: String,
//        passsword: String
//    ) {
//        val insertedRowId = databasehelper.insertUserregister(username, email, mobile,passsword)
//        if (insertedRowId != -1L) {
//            Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show()
////            val intent = Intent(this, sign_in::class.java)
////            startActivity(intent)
////            finish()
//        } else {
//            Toast.makeText(this, "Signup Failed", Toast.LENGTH_SHORT).show()
//        }
//    }
//
//
//
//
