package com.example.lab4_test

import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailEt = findViewById<EditText>(R.id.etEmail)
        val passwordEt = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)

        btnLogin.setOnClickListener {
            val email = emailEt.text.toString()
            val password = passwordEt.text.toString()
            if (UserStore.login(email, password)) {
                Toast.makeText(this, "Login Success!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Invalid Email or Password!", Toast.LENGTH_SHORT).show()
            }
        }

        // Make only "Sign Up" clickable
        val text = "Do you have account ? Sign Up"
        val spannable = SpannableString(text)
        val start = text.indexOf("Sign Up")
        val end = start + "Sign Up".length

        val clickable = object : ClickableSpan() {
            override fun onClick(widget: View) {
                // Open SignUpActivity
                startActivity(Intent(this@MainActivity, SignUpActivity::class.java))
            }
        }
        spannable.setSpan(clickable, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        tvSignUp.text = spannable
        tvSignUp.movementMethod = LinkMovementMethod.getInstance()
        tvSignUp.highlightColor = getColor(android.R.color.transparent)
    }
}
