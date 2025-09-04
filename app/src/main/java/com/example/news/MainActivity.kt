package com.example.news

import NewsList
import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.news.ui.theme.NewsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(top = 15.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {

                },
                placeholder = {
                    Text(
                        "Buscar...",
                        color = Color.Black
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search, "Search",
                        tint = Color.Gray
                    )
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(200.dp),
                singleLine = true
            )


        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 23.dp)
        )
        {
            Text(
                text = "Noticias",
                fontWeight = FontWeight.Bold,
                fontSize = 23.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(12.dp)

            )
            Text(
                text = "Eventos",
                fontWeight = FontWeight.Bold,
                fontSize = 23.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(12.dp)

            )

            Text(
                text = "Clima",
                fontWeight = FontWeight.Bold,
                fontSize = 23.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(12.dp)

            )
        }
        Box(
            modifier = Modifier
                .padding(horizontal = 64.dp)
                .background(Color.Blue, shape = RoundedCornerShape(16.dp))
                .width(38.dp)
                .height(5.dp)

        ) {

        }

        LazyRow(   //  Con esto ya quedan en horizontal con scroll
            modifier = Modifier
                .padding(vertical = 15.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .padding(7.dp)
                        .background(Color.Blue, shape = RoundedCornerShape(16.dp))
                        .width(240.dp)
                        .height(180.dp)
                ) {
                    Column(modifier = Modifier.padding(28.dp)) {
                        Text(
                            "El presidente de EE.UU. no muestra signos de arrepentimiento...",
                            fontSize = 19.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            "Febrero 08 - 2024",
                            color = Color.White,

                            fontSize = 11.sp,

                            )
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .padding(8.dp)
                        .background(Color.Blue, shape = RoundedCornerShape(16.dp))
                        .width(240.dp)
                        .height(180.dp)
                ) {
                    Column(modifier = Modifier.padding(28.dp)) {
                        Text(
                            "Bañarse en la piscina del desierto de Cleopatra",
                            fontSize = 19.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            "Febrero 08 - 2024",
                            color = Color.White,

                            fontSize = 11.sp,

                            )
                    }
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .padding(8.dp)
                        .background(Color.Blue, shape = RoundedCornerShape(16.dp))
                        .width(240.dp)
                        .height(180.dp)
                ) {
                    Column(modifier = Modifier.padding(28.dp)) {
                        Text(
                            "Gigantes tecnologias",
                            fontSize = 19.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            "Febrero 08 - 2024",
                            color = Color.White,

                            fontSize = 11.sp,

                            )
                    }
                }
            }
        }

        Text(
            text = "Alrededor del header mundo",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.Black
        )
        NewsList()
    }


}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsPreview() {
    NewsTheme {
        HomeScreen()
    }
}
