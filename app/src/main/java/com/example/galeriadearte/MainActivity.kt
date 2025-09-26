package com.example.galeriadearte

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.min
import com.example.galeriadearte.ui.theme.GaleriaDeArteTheme

data class Artwork(
    val imageRes: Int,
    val titleRes: Int,
    val artistRes: Int,
    val year: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GaleriaDeArteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GaleriaDeArteApp()
                }
            }
        }
    }
}

@Composable
fun GaleriaDeArteApp() {
    val artworks = listOf(
        Artwork(R.drawable.elgrito, R.string.title_el_grito, R.string.artist_el_grito, "1893"),
        Artwork(R.drawable.elnacimientodevenus, R.string.title_nacimiento_venus, R.string.artist_nacimiento_venus, "1484-1486"),
        Artwork(R.drawable.lacapillasixtina, R.string.title_capilla_sixtina, R.string.artist_capilla_sixtina, "1508-1512"),
        Artwork(R.drawable.lajovendelaperla, R.string.title_joven_perla, R.string.artist_joven_perla, "c. 1665"),
        Artwork(R.drawable.lamuertedemarat, R.string.title_muerte_marat, R.string.artist_muerte_marat, "1793"),
        Artwork(R.drawable.lanocheestrellada, R.string.title_noche_estrellada, R.string.artist_noche_estrellada, "1889"),
        Artwork(R.drawable.lapersistenciadelamemoria, R.string.title_persistencia_memoria, R.string.artist_persistencia_memoria, "1931")
    )

    var currentArtworkIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Imagen
        AnimatedContent(
            targetState = artworks[currentArtworkIndex],
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 16.dp)
        ) { artwork ->
            ArtworkWall(artwork)
        }

        Spacer(modifier = Modifier.size(24.dp))

        // Caja de texto (con ancho máximo controlado)
        AnimatedContent(
            targetState = artworks[currentArtworkIndex],
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            modifier = Modifier.widthIn(max = 600.dp) // Máx 600dp en tablet
        ) { artwork ->
            ArtworkDescriptor(artwork)
        }

        Spacer(modifier = Modifier.size(24.dp))

        // Botones (también ancho controlado)
        Box(
            modifier = Modifier.widthIn(max = 600.dp)
        ) {
            DisplayController(
                onPrevious = {
                    currentArtworkIndex =
                        if (currentArtworkIndex == 0) artworks.lastIndex else currentArtworkIndex - 1
                },
                onNext = {
                    currentArtworkIndex =
                        if (currentArtworkIndex == artworks.lastIndex) 0 else currentArtworkIndex + 1
                }
            )
        }
    }
}

@Composable
fun ArtworkWall(artwork: Artwork) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp
    val maxImageSize = min(screenWidth * 0.8f, screenHeight * 0.5f) // 80% del ancho o 50% del alto
    val paddingSize = if (screenWidth > 600.dp) 16.dp else 8.dp

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Surface(
            modifier = Modifier
                .border(2.dp, Color.Gray)
                .padding(paddingSize),
            shadowElevation = 8.dp,
            shape = MaterialTheme.shapes.medium
        ) {
            Image(
                painter = painterResource(id = artwork.imageRes),
                contentDescription = stringResource(artwork.titleRes),
                modifier = Modifier
                    .size(maxImageSize)
                    .padding(paddingSize),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun ArtworkDescriptor(artwork: Artwork) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.LightGray,
        shadowElevation = 4.dp,
        shape = MaterialTheme.shapes.small
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(artwork.titleRes),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "${stringResource(artwork.artistRes)} (${artwork.year})",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DisplayController(onPrevious: () -> Unit, onNext: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onPrevious,
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Anterior")
            Spacer(modifier = Modifier.size(8.dp))
            Text("Anterior")
        }
        Button(
            onClick = onNext,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Text("Siguiente")
            Spacer(modifier = Modifier.size(8.dp))
            Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "Siguiente")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GaleriaDeArtePreview() {
    GaleriaDeArteTheme {
        GaleriaDeArteApp()
    }
}
