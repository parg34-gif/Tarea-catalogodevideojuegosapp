package com.example.gamelist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Game(
    val titulo: String,
    val plataforma: String,
    val imagen: Int
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    GameScreen()
                }
            }
        }
    }
}

@Composable
fun GameScreen() {

    val games = listOf(

        Game("The Legend of Zelda", "Nintendo Switch", R.drawable.zelda),
        Game("God of War", "PlayStation 5", R.drawable.gow),
        Game("Halo Infinite", "Xbox Series X", R.drawable.halo),
        Game("Minecraft", "Multiplatforma", R.drawable.minecraft),
        Game("Fortnite", "PC", R.drawable.fortnite),
        Game("Resident Evil 4", "PlayStation 5", R.drawable.re4),
        Game("Roblox", "Multiplatforma", R.drawable.roblox),
        Game("Cyberpunk 2077", "PC", R.drawable.cyberpunk),
        Game("Mario Kart 8", "Nintendo Switch", R.drawable.mariokart),
        Game("Red Dead Redemption 2", "PlayStation 4", R.drawable.rdr2)

    )

    Scaffold { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp),

            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            items(games) { game ->

                Card(

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),

                        verticalAlignment = Alignment.CenterVertically

                    ) {

                        Image(

                            painter = painterResource(id = game.imagen),

                            contentDescription = game.titulo,

                            contentScale = ContentScale.Crop,

                            modifier = Modifier
                                .size(100.dp)
                                .clip(RoundedCornerShape(16.dp))

                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {

                            Text(

                                text = game.titulo,

                                fontSize = 20.sp,

                                fontWeight = FontWeight.Bold,

                                color = MaterialTheme.colorScheme.onPrimaryContainer

                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(

                                text = game.plataforma,

                                fontSize = 16.sp,

                                color = MaterialTheme.colorScheme.onPrimaryContainer

                            )
                        }
                    }
                }
            }
        }
    }
}