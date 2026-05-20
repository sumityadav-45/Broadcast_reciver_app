package com.example.broadcastreceiver

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import android.os.Bundle
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Inhe static (companion object) banaya hai taaki MyReceiver inhe update kar sake
    companion object {
        lateinit var statusText: TextView
        lateinit var statusIcon: ImageView
        lateinit var batteryProgress: ProgressBar
        lateinit var batteryLabel: TextView
        lateinit var lastUpdateText: TextView
    }

    private val receiver = MyReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // XML se Views ko connect karna
        statusText = findViewById(R.id.statusText)
        statusIcon = findViewById(R.id.statusIcon)
        batteryProgress = findViewById(R.id.batteryProgress)
        batteryLabel = findViewById(R.id.batteryLabel)
        lastUpdateText = findViewById(R.id.lastUpdateText)

        // Saare features ke filters ek saath
        val filter = IntentFilter().apply {
            addAction(WifiManager.WIFI_STATE_CHANGED_ACTION)
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
            addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED)
            addAction(Intent.ACTION_POWER_CONNECTED)
            addAction(Intent.ACTION_POWER_DISCONNECTED)
            addAction(Intent.ACTION_SCREEN_ON)
            addAction(Intent.ACTION_SCREEN_OFF)
            addAction(Intent.ACTION_BATTERY_CHANGED)
            addAction(ConnectivityManager.CONNECTIVITY_ACTION) // Data/Internet
            addAction("android.location.PROVIDERS_CHANGED")    // Location
        }

        registerReceiver(receiver, filter)
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(receiver)
    }
}