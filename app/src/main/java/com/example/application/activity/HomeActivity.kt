package com.example.application.activity

import android.os.Bundle
import android.util.Log
import com.example.application.R

class HomeActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val isGuest = intent.getBooleanExtra("is_guest", true)
        if (isGuest) {
            Log.d(tag, "Открыт главный экран для гостя")
        } else {
            Log.d(tag, "Открыт главный экран для пользователя")
        }
    }
}
