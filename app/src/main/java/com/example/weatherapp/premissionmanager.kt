package com.example.weatherapp

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
fun LocationPermissionScreen() {

    val context = LocalContext.current
     var permission_granted by remember { mutableStateOf(false) }

    val launcher= rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {

        permission_granted = it
    }

    LaunchedEffect(Unit) {

        if(ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)== PackageManager.PERMISSION_GRANTED){

            permission_granted=true
        }
        else{

            launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    if(permission_granted){
        Homescreen()
    }
    else{
        Text("Location Permission Denied")
    }

}