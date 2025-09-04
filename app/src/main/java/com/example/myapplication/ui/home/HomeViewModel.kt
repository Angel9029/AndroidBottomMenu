package com.example.myapplication.ui.home

import android.graphics.Color
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    private val colors = intArrayOf(Color.RED, Color.BLUE, Color.CYAN, Color.BLACK);
    var index = 0;

    private val _text = MutableLiveData<String>().apply {
        value = "Bienvenido a la pantalla principal!"
    }
    val text: LiveData<String> = _text

    fun clickHandler (button: Button, textView: TextView) {
        button.setOnClickListener {
            index += 1;
            textView.setTextColor(colors[index % colors.size])
            textView.setText("Texto Cambiado $index veces!")
        }
    }
}