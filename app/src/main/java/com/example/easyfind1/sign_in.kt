package com.example.easyfind1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.easyfind1.databinding.ActivitySignInBinding
import com.example.easyfind1.db.DBHelper
import com.google.firebase.auth.FirebaseAuth

class sign_in : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val dbHelper = DBHelper(this)
        firebaseAuth = FirebaseAuth.getInstance()

        val login = findViewById<Button>(R.id.login)

        login.setOnClickListener {


            val username = binding.username.text.toString()
            val password = binding.password.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                val isUserValid = dbHelper.checkUser(username, password)
                if (isUserValid) {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                    val intntt = Intent(this, MainActivity::class.java)
                    startActivity(intntt)
                }
            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }


        }
        val signup = findViewById<Button>(R.id.signup)

        signup.setOnClickListener {
            // startActivity(Intent(this, sign_up::class.java))

            var signup = Intent(this, sign_up::class.java)
            startActivity(signup)
        }

        val f_password = findViewById<TextView>(R.id.f_password)

        f_password.setOnClickListener {

            val f_password = Intent(this, forget::class.java)
            startActivity(f_password)
        }
    }
}



//
//                databaseHelper = databasehelper(this)
//                binding.login.setOnClickListener {
//                    val loginname = binding.username.text.toString()
//                    val loginpassword = binding.password.text.toString()
//
//                    // registerDatabase(registername, registeremail, registerphone, registeraddress, registerstate, registerpasssword)
//                    (loginname,password)
//
////                }
////                binding.signupRedirect.setOnClickListener {
////                    val intent = Intent(this, signup::class.java)
////                    startActivity(intent)
////                    finish()
////                }
////        binding.forgetRedirect.setOnClickListener {
////            val intent = Intent(this, SignupActivity::class.java)
////            startActivity(intent)
////            finish()
////        }
//            }
//
//
//
//
//            private fun signindatabase(
//                username: String,
//                password: String
//            ) {
//                val insertedRowId = databaseHelper.readUser(username, password)
//                if (insertedRowId ) {
//                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
//                    val Intentent = Intent(this, MainActivity::class.java)
//                    startActivity(Intentent)
//                    finish()
//                } else {
//                    Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show()
//
//                }
//            }
//        }
//
//
//
//    }
//    }
//
//
//
//
