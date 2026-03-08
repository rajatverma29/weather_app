package com.example.weatherapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.weather_data_model.weatherdata

@Composable
fun CurrentConditionTiles(
    weatherdata: MutableState<weatherdata?>,
    icon: Int,
    headtext: String,
    subtext: String
) {

    val isday = weatherdata.value?.current?.is_day == 1



    Box(
        Modifier
            .padding(5.dp)
            .border(
                2.dp,
                color = if (isday) Color.Black.copy(0.1f) else Color.White.copy(0.1f),
                shape = RoundedCornerShape(20.dp)
            )
    ) {


        Row(
            Modifier.padding(horizontal = 10.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(contentAlignment = Alignment.Center) {
                Image(
                    painterResource(icon),
                    contentDescription = null,
                    Modifier.size(40.dp),
                    colorFilter = ColorFilter.tint(if (isday) Color.Black else Color.White)
                )
            }

            Column(Modifier.padding(start = 10.dp)) {

                Text(
                    headtext,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isday) Color.Black else Color.White
                )

                Text(
                    subtext,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 5.dp),
                    color = if (isday) Color.Black else Color.White
                )


            }
        }


    }

}

