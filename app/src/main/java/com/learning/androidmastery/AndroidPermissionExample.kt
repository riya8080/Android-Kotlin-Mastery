package com.learning.androidmastery

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class AndroidPermissionExample : ComponentActivity() {

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val allGranted = permissions.values.all { it }

            if (allGranted) {
                Toast.makeText(
                    this,
                    "Ble permission granted",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Ble permission denied",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val button = Button(this).apply {
            text = "Request BLE Permission"
            setOnClickListener {
                requestBlePermissions()
            }
        }
        setContentView(button)
    }

    private fun requestBlePermissions() {
        val permissions = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S){
            arrayOf(
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_CONNECT
            )
        }else{
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION)
        }

        val missingPermissions = permissions.filter {
            ContextCompat.checkSelfPermission(
                this,
                it
            ) != PackageManager.PERMISSION_GRANTED
        }

        if(missingPermissions.isEmpty()){
            Toast.makeText(
                this,
                "Permission already granted",
                Toast.LENGTH_SHORT
            ).show()
        }else{
            permissionLauncher.launch(missingPermissions.toTypedArray())
        }
    }
}

/**
 * 1. registerForActivityResult() registers a permission request and its callback.
 * 2. RequestMultiplePermissions() allows us to request multiple permissions together.
 * 3. Build.VERSION.SDK_INT checks the Android version.
 * 4. Android 12+ requests BLE scan and connect permissions.
 * 5. Older versions request location permission for BLE scanning.
 * 6. checkSelfPermission() checks whether each permission is already granted.
 * 7. launch() displays the system permission request when permissions are missing.
 * 8. The callback receives the user's decisions.*/
