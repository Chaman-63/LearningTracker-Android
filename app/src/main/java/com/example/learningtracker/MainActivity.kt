package com.example.learningtracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val etTask = findViewById<EditText>(R.id.etTask)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val tvTaskList = findViewById<TextView>(R.id.tvTaskList)

        btnAdd.setOnClickListener {
            val task = etTask.text.toString()
            if (task.isNotEmpty()) {
                tvTaskList.text = task
                etTask.text.clear()
            }
        }

    }
}