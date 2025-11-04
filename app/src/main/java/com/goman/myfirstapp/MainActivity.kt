package com.goman.myfirstapp

import android.annotation.SuppressLint
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.core.text.set
import kotlinx.coroutines.delay

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var editText: EditText
    private lateinit var buttonChangeText: Button
    private lateinit var buttonChangeColorText: Button
    private lateinit var buttonChangeSizeText: Button
    private lateinit var buttonChangeColorBackground: Button
    private lateinit var layout1: LinearLayout
    private val colors = listOf(Color.RED, Color.BLUE, Color.GREEN)
    private lateinit var buttonResetValues: Button
    private var countSize: Int = 0
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    private lateinit var switcher: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textView)
        editText = findViewById(R.id.editTextInput)
        buttonChangeText = findViewById(R.id.buttonChangeText)
        buttonChangeColorText = findViewById(R.id.buttonChangeColorText)
        buttonChangeSizeText = findViewById(R.id.buttonChangeSizeText)
        buttonChangeColorBackground = findViewById(R.id.buttonChangeColorBackground)
        layout1 = findViewById(R.id.layout)
        buttonResetValues = findViewById(R.id.buttonResetValues)
        switcher = findViewById(R.id.switcher)

        //default values

        var defaultText = textView.text.toString();
        var defaultEditTextFieldValue = ""
        var defaultColorText = Color.BLACK
        var defaultSizeText = 24f
        var defaultColorBackground = Color.WHITE

        buttonChangeText.setOnClickListener {
            if (!editText.text.toString().isNullOrEmpty()) {
                textView.text = editText.text.toString();
            }
        }

        buttonChangeColorText.setOnClickListener {
            textView.setTextColor(colors.random())
        }

        buttonChangeSizeText.setOnClickListener {
            val sizes = listOf(14f, 18f, 22f)
            textView.textSize = sizes[countSize]
            countSize++
            if (countSize >= 3){
                countSize = 0;
            }
        }

        buttonChangeColorBackground.setOnClickListener {
            layout1.setBackgroundColor(Color.BLACK)
        }

        buttonResetValues.setOnClickListener {
            textView.text = defaultText;
            editText.setText(defaultEditTextFieldValue)
            textView.setTextColor(defaultColorText)
            textView.textSize = defaultSizeText;
            layout1.setBackgroundColor(defaultColorBackground)
        }
        switcher.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked){
                textView.visibility = View.INVISIBLE
            }
            else{
                textView.visibility = View.VISIBLE
            }
        }
    }

}
