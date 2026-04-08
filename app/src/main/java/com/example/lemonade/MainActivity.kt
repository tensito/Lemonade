package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonadeScreen(

                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LemonadeScreen(modifier: Modifier = Modifier){
    var taps by remember {mutableIntStateOf(0)}
    var tapsNeeded by remember { mutableIntStateOf((1..4).random()) }
    var resourceQueue by remember { mutableIntStateOf(1) }
    val resources = when(resourceQueue){
        1 -> ResourceState(R.string.first_text, R.drawable.lemon_tree)
        2 -> ResourceState(R.string.second_text, R.drawable.lemon_squeeze)
        3 -> ResourceState(R.string.third_text, R.drawable.lemon_drink)
        else -> ResourceState(R.string.fourth_text, R.drawable.lemon_restart)
    }
    Column(){
        Box(contentAlignment = Alignment.Center,
            modifier = modifier
                .height(60.dp)
                .background(Color.Yellow)
                .fillMaxWidth()
            ){
            Text(
                text = stringResource(R.string.title_text),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                textAlign = TextAlign.Center
            )
        }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Box(
                    contentAlignment = Alignment.Center, modifier = Modifier
                        .size(230.dp)
                        .background(
                            Color(0xFF72e085),
                            shape = RoundedCornerShape(50.dp)
                        )
                        .clickable{ when(resourceQueue){
                            1 -> resourceQueue = 2
                            2 -> {taps++
                                if(taps >= tapsNeeded){
                                    resourceQueue = 3
                                    taps = 0
                                    tapsNeeded = (1..4).random()
                                }}
                            3 -> resourceQueue = 4
                            4 -> resourceQueue = 1
                        }}
                ) {
                    Image(
                        painter = painterResource(resources.imageRes),
                        contentDescription = null,
                    )
                }
                Spacer(
                    modifier = Modifier
                        .height(16.dp)
                )
                Text(
                    text = stringResource(resources.textRes),
                    textAlign = TextAlign.Center
                )
            }

    }
}

data class ResourceState(val textRes: Int, val imageRes: Int)

@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonadeScreen()
    }
}