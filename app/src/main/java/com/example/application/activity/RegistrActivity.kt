package com.example.application.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.application.R

class RegistrActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registr)

        val etName = findViewById<EditText>(R.id.etFirstName)
        val etLastName = findViewById<EditText>(R.id.etLastName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirm = findViewById<EditText>(R.id.etConfirmPassword)

        val btnRegister = findViewById<Button>(R.id.btnSignUp)
        val tvLogin = findViewById<TextView>(R.id.tvSignIn)

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val lastName = etLastName.text.toString().trim()
            val ageText = etAge.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirm.text.toString().trim()

            if (validateData(name, lastName, ageText, email, password, confirm)) {
                val age = ageText.toInt()

                val resultIntent = Intent()

                resultIntent.putExtra("first_name", name)
                resultIntent.putExtra("last_name", lastName)
                resultIntent.putExtra("age", ageText)
                resultIntent.putExtra("email", email)
                resultIntent.putExtra("password", password)

                val user = User(name, lastName, age, email, password)
                resultIntent.putExtra("user_object", user)

                setResult(RESULT_OK, resultIntent)
                Toast.makeText(this, "Успешная регистрация!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        tvLogin.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateData(
        name: String,
        lastName: String,
        age: String,
        email: String,
        password: String,
        confirm: String
    ): Boolean {

        if (name.isEmpty() || lastName.isEmpty() || age.isEmpty() ||
            email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return false
        }

        if (password != confirm) {
            Toast.makeText(this, "Пароли не совпадают", Toast.LENGTH_SHORT).show()
            return false
        }

        if (password.length < 6) {
            Toast.makeText(this, "Пароль слишком короткий", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!email.contains("@")) {
            Toast.makeText(this, "Некорректный email", Toast.LENGTH_SHORT).show()
            return false
        }

        val ageNum = age.toIntOrNull()
        if (ageNum == null || ageNum < 1 || ageNum > 100) {
            Toast.makeText(this, "Некорректный возраст", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }
}
