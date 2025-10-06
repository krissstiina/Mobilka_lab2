package com.example.application.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import com.example.application.R

class OnBoardActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnLogin.setOnClickListener {
            Log.d(tag, "Переход к входу")
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }

        btnRegister.setOnClickListener {
            Log.d(tag, "Переход к регистрации")
            val intent = Intent(this, RegistrActivity::class.java)
            startActivity(intent)
        }
    }
}
