package com.example.lifecycledemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("Lifecycle Demo", "Application created")
    }

    override fun onStart() {
        super.onStart()

        Log.d("Lifecycle Demo", "Application Started")
    }

    override fun onResume() {
        super.onResume()

        Log.d("Lifecycle Demo", "Application is ready for user interaction")
        finish()
    }

    override fun onPause() {
        super.onPause()

        Log.d("Lifecycle Demo", "Application Loses focus")
    }

    override fun onStop() {
        super.onStop()

        Log.d("Lifecycle Demo", "Application is no longer visable")
    }

    override fun onDestroy() {
        super.onDestroy()

        Log.d("Lifecycle Demo", "Application is being destroyed")
    }
}

//Question: Which lifecycle methods are called when the app starts?
//Answer: OnCreate(), onStart(), onResume()

//Question: What happens when you press the Home button?
//Answer: onPause() and onStop() are called

//Question: Why is onCreate() not called when returning to an already-running app?
//Answer: Because the App is already running so it just brings it back up on screen

//Question: When is onDestroy() called?
//Answer: When the app is fully shut down

//Question: Why is onDestroy() not always guaranteed to execute?
//Answer: In the event a user shuts there phone down it might not have time.