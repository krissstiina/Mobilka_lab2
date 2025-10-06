package com.example.application.activity

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.widget.EditText
import com.example.application.R

class SignInActivity : BaseActivity() {

    companion object {
        const val SIGN_UP_REQUEST_CODE = 1001
        const val IS_GUEST = "is_guest"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val userExists = checkUser(email, password)

                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra(IS_GUEST, !userExists)

                if (userExists) {
                    Log.d(tag, "Успешный вход: $email")
                } else {
                    Log.d(tag, "Вход как гость")
                    Toast.makeText(this, "Вход как гость", Toast.LENGTH_SHORT).show()
                }

                startActivity(intent)
            } else {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            }
        }

        tvSignUp.setOnClickListener {
            val intent = Intent(this, RegistrActivity::class.java)
            startActivityForResult(intent, SIGN_UP_REQUEST_CODE)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == SIGN_UP_REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                val name = data.getStringExtra("first_name") ?: ""
                val lastName = data.getStringExtra("last_name") ?: ""
                val age = data.getStringExtra("age") ?: ""
                val email = data.getStringExtra("email") ?: ""
                val password = data.getStringExtra("password") ?: ""

                var user: User? = null
                try {
                    user = if (Build.VERSION.SDK_INT >= 33) {
                        data.getSerializableExtra("user_object", User::class.java)
                    } else {
                        data.getSerializableExtra("user_object") as User
                    }
                } catch (e: Exception) {
                    Log.e(tag, "Ошибка получения объекта", e)
                }

                if (user != null) {
                    showUserInfo(user)
                    saveUser(user.email, user.password)
                    Log.d(tag, "Получили данные через объект")
                } else if (name.isNotEmpty()) {
                    showUserInfo(name, lastName, age, email)
                    saveUser(email, password)
                    Log.d(tag, "Получили данные через строки")
                }
            }
        }
    }

    private fun showUserInfo(user: User) {
        showUserInfo(user.firstName, user.lastName, user.age.toString(), user.email)
    }

    private fun showUserInfo(name: String, lastName: String, age: String, email: String) {
        val etEmail = findViewById<EditText>(R.id.etEmail)
        etEmail.setText(email)

        Toast.makeText(this, "Добро пожаловать, $name!", Toast.LENGTH_LONG).show()
        Log.d(tag, "Пользователь $name зарегистрирован")
    }

    private fun checkUser(email: String, password: String): Boolean {
        val prefs = getSharedPreferences("app_data", MODE_PRIVATE)
        val savedEmail = prefs.getString("user_email", "")
        val savedPassword = prefs.getString("user_password", "")

        return email == savedEmail && password == savedPassword
    }

    private fun saveUser(email: String, password: String) {
        val prefs = getSharedPreferences("app_data", MODE_PRIVATE)
        val editor = prefs.edit()
        editor.putString("user_email", email)
        editor.putString("user_password", password)
        editor.apply()
    }
}


