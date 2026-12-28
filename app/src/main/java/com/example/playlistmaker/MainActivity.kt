package com.example.playlistmaker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.Toast
import android.view.View

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val searchButton = findViewById<Button>(R.id.search_button)
        val mediaButton = findViewById<Button>(R.id.media_button)
        val settingsButton = findViewById<Button>(R.id.settings_button)


        //анонимный класс
        val searchClickListener: View.OnClickListener = object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(this@MainActivity, "Вжух: Поиск!", Toast.LENGTH_SHORT).show()
            }
        }
        searchButton.setOnClickListener(searchClickListener)

        // лямбда выражение
        mediaButton.setOnClickListener {
            Toast.makeText(this@MainActivity, "Вжух: Медиатека!", Toast.LENGTH_SHORT).show()
        }

        //лямбда выражение
        settingsButton.setOnClickListener {
            Toast.makeText(this@MainActivity, "Вжух: Настройки!", Toast.LENGTH_SHORT).show()
        }
    }
}