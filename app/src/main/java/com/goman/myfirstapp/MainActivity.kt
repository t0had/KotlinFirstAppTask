package com.goman.myfirstapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы по ID
        val textView: TextView = findViewById(R.id.textView)
        val button: Button = findViewById(R.id.button)
        val button1: Button = findViewById(R.id.button1)

        // Добавляем обработчик нажатия на TextView
        textView.setOnClickListener {
            textView.text = "Текст изменен по клику на текст!"
        }
        button.setOnClickListener {
            textView.text = "Текст изменен по клику кнопки!"
        }

        button1.setOnClickListener {
            button1.text = "ТЫ ИЗМЕНИЛ ТЕКСТ ЭТОЙ КНОПКИ ВАУ"
        }
    }
}
