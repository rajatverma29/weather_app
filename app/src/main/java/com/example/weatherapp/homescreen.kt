package com.example.weatherapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.Retrofit_and_Apiservice.Retrofit_instance
import com.example.weatherapp.weather_data_model.weatherdata
import com.google.android.gms.location.LocationServices
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.tasks.await


@Composable
fun Homescreen(modifier: Modifier = Modifier) {


    val Weather = remember { mutableStateOf<weatherdata?>(null) }
    val isday = Weather.value?.current?.is_day == (1 ?: true)
    val context = LocalContext.current
    val locationclient = LocationServices.getFusedLocationProviderClient(context)
    var longitude by remember { mutableStateOf<Double?>(null) }
    var latitude by remember { mutableStateOf<Double?>(null) }
    val hazeState= remember { HazeState() }



    LaunchedEffect(Unit) {

        val location = locationclient.lastLocation.await()

        location?.let { location ->

            longitude = location.longitude
            latitude = location.latitude
        }
    }
    LaunchedEffect(longitude, latitude) {

        if (longitude != null && latitude != null) {

            Weather.value = Retrofit_instance.weatherapi.getWeatherdata(
                "fa31af6665b84afd8e473554260303", "$latitude,$longitude"
            )
        }
    }


    Box(Modifier.fillMaxSize()) {


        Box(
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .hazeSource(hazeState)

        ) {

            Image(
                painterResource(if (isday) R.drawable.daysky else R.drawable.nightsky),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()

            )
        }


        Column(Modifier.fillMaxSize()) {


            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 50.dp, start = 40.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painterResource(R.drawable.map_pin),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(
                        Color.White
                    ),
                    modifier = Modifier
                        .size(50.dp)
                        .padding(end = 10.dp)
                )


                Text(
                    Weather.value?.location?.name ?: "",
                    fontSize = 40.sp,
                    color = if (isday) Color.Black else Color.White,
                    fontWeight = FontWeight.SemiBold,

                    )
            }


            Box(Modifier.padding(30.dp)) {

                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painterResource(if (isday) R.drawable.sun else R.drawable.moon),
                        contentDescription = null,
                        modifier = Modifier.size(160.dp)
                    )

                    Text(
                        " ${Weather.value?.current?.temp_c?: "--"}°",
                        fontSize = 70.sp,
                        fontWeight = FontWeight.Bold,
                        style = TextStyle(
                            drawStyle = Stroke(10f), color = if(isday)Color.Black else Color.White
                        ),
                        modifier = Modifier.padding(start = 20.dp)
                    )
                }
            }

            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .hazeEffect(hazeState)

                    .border(1.dp, color = if(isday) Color.Black.copy(0.1f) else Color.White.copy(0.1f), shape = RoundedCornerShape(20.dp))

            ) {


                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), Modifier.padding(10.dp)
                ) {

                    item { CurrentConditionTiles(Weather
                            ,R.drawable.leaf_plant_svgrepo_com, "AQI", "${Weather.value?.current?.air_quality?.us_epa_index?: "- -"}"
                    ) }
                    item {
                        CurrentConditionTiles(Weather,
                            R.drawable.rain_svgrepo_com,
                            "Precipitation",
                            "${Weather.value?.current?.precip_mm ?: "- -"} mm"
                        )
                    }
                    item {
                        CurrentConditionTiles(Weather,
                            R.drawable.weather_humidity_rain_svgrepo_com,
                            "Humidity",
                            "${Weather.value?.current?.humidity ?: "- -"} %"
                        )
                    }
                    item {
                        CurrentConditionTiles(Weather,
                            R.drawable.uv_cut_svgrepo_com,
                            "UV Index",
                            "${Weather.value?.current?.uv ?: "- -"}"
                        )
                    }
                    item {
                        CurrentConditionTiles(Weather,
                            R.drawable.wind_svgrepo_com,
                            "Wind",
                            "${Weather.value?.current?.wind_kph ?: "- -"} Km/h"
                        )
                    }
                    item {
                        CurrentConditionTiles(Weather,
                            R.drawable.gauge_low_svgrepo_com,
                            "Pressure",
                            "${Weather.value?.current?.pressure_mb ?: "- -"} mb"
                        )
                    }


                }

            }


        }


    }


}

@Preview()
@Composable
private fun prevhome() {

    Homescreen()

}

