package com.example.broadcastreceiver

import android.bluetooth.BluetoothAdapter
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import android.os.BatteryManager
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.*

class MyReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        val action = intent?.action ?: return
        val time = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

        // Time update in UI
        MainActivity.lastUpdateText.text = "Last event at: $time"

        when (action) {
            // 🔌 Charging Status
            Intent.ACTION_POWER_CONNECTED -> {
                showToast(context, "Charger Connected! ⚡")
                updateUI("Charger Connected ⚡", android.R.drawable.ic_lock_idle_charging)
            }
            Intent.ACTION_POWER_DISCONNECTED -> {
                showToast(context, "Charger Removed! 🔋")
                updateUI("Charger Removed 🔋", android.R.drawable.ic_lock_idle_low_battery)
            }

            // 🔋 Battery Update
            Intent.ACTION_BATTERY_CHANGED -> {
                val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
                val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
                val pct = (level * 100 / scale.toFloat()).toInt()
                MainActivity.batteryLabel.text = "Battery: $pct%"
                MainActivity.batteryProgress.progress = pct
            }

            // ✈️ Airplane Mode
            Intent.ACTION_AIRPLANE_MODE_CHANGED -> {
                val state = intent.getBooleanExtra("state", false)
                val msg = if (state) "Airplane Mode ON ✈️" else "Airplane Mode OFF ✈️"
                showToast(context, msg)
                updateUI(msg, android.R.drawable.ic_menu_send)
            }

            // 📶 WiFi
            WifiManager.WIFI_STATE_CHANGED_ACTION -> {
                val state = intent.getIntExtra(WifiManager.EXTRA_WIFI_STATE, WifiManager.WIFI_STATE_UNKNOWN)
                if (state == WifiManager.WIFI_STATE_ENABLED) {
                    showToast(context, "WiFi is ON 📶")
                    updateUI("WiFi ON", android.R.drawable.ic_menu_compass)
                } else if (state == WifiManager.WIFI_STATE_DISABLED) {
                    showToast(context, "WiFi is OFF 📶")
                    updateUI("WiFi OFF", android.R.drawable.ic_menu_close_clear_cancel)
                }
            }

            // 🔵 Bluetooth
            BluetoothAdapter.ACTION_STATE_CHANGED -> {
                val state = intent.getIntExtra(BluetoothAdapter.EXTRA_STATE, BluetoothAdapter.ERROR)
                if (state == BluetoothAdapter.STATE_ON) {
                    showToast(context, "Bluetooth is ON 🔵")
                    updateUI("Bluetooth ON", android.R.drawable.stat_sys_data_bluetooth)
                } else if (state == BluetoothAdapter.STATE_OFF) {
                    showToast(context, "Bluetooth is OFF 🔵")
                    updateUI("Bluetooth OFF", android.R.drawable.stat_sys_data_bluetooth)
                }
            }

            // 📍 Location
            "android.location.PROVIDERS_CHANGED" -> {
                showToast(context, "GPS/Location Changed 📍")
                updateUI("GPS Settings Changed", android.R.drawable.ic_menu_mylocation)
            }

            // 🌐 Network/Data
            ConnectivityManager.CONNECTIVITY_ACTION -> {
                updateUI("Data/Internet Changed", android.R.drawable.ic_menu_share)
            }
        }
    }

    // Pop-up message (Toast) dikhane ke liye function
    private fun showToast(context: Context?, message: String) {
        if (context != null) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateUI(msg: String, iconRes: Int) {
        MainActivity.statusText.text = msg
        MainActivity.statusIcon.setImageResource(iconRes)
    }
}