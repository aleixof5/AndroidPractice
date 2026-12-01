package com.aleixof.androidpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.aleixof.androidpractice.ui.theme.AndroidPracticeTheme
import com.aleixof.androidpractice.exercisesbasicoskotlin.TaskScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AndroidPracticeTheme {
                TaskScreen()
            }
        }
    }
}