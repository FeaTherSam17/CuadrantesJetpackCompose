package com.samafther.cuadrantedecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.samafther.cuadrantedecompose.ui.theme.CuadranteDeComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CuadranteDeComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    QuadrantsCompose(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun QuadrantsCompose(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
    ){
        Row(
            modifier = Modifier.weight(1f)//Peso de la distribución 
        ) {
            Cuadrante(
                title = stringResource(R.string.composable_tilte_text)
                ,content = stringResource(R.string.content_composable_text)
                ,Color(0xFFEADDFF)
                ,modifier = Modifier.weight(1f)
            )
            Cuadrante(
                title = stringResource(R.string.title_image_text)
                ,content = stringResource(R.string.content_image_text)
                ,backgroundColor = Color(0xFFD0BCFF)
                ,modifier = Modifier.weight(1f)

            )

        }
        Row(
            modifier = Modifier.weight(1f)
        ) {
            Cuadrante(
                title = stringResource(R.string.title_row_text)
                ,content = stringResource(R.string.content_row_text)
                , backgroundColor = Color(0xFFB69DF8)
                ,modifier = Modifier.weight(1f)

            )
            Cuadrante(
                title = stringResource(R.string.title_column_text)
                ,content = stringResource(R.string.content_column_text)
                , backgroundColor = Color(0xFFF6EDFF)
                ,modifier = Modifier.weight(1f)

            )
        }

    }
}

@Composable
fun Cuadrante(title: String,content: String, backgroundColor: Color,modifier: Modifier){
        Column(
            //Se le agrega el modifier por parametro pues ya tiene la configuracion
            //de la distribución
            modifier = modifier.fillMaxSize().background(backgroundColor).padding(16.dp)
            , horizontalAlignment = Alignment.CenterHorizontally
            , verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title
                , fontWeight = FontWeight.Bold
                , modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = content
                , style = TextStyle.Default
                , textAlign = TextAlign.Justify
            )
        }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    CuadranteDeComposeTheme {
        //Greeting("Android")
        //Cuadrante()
        QuadrantsCompose()
    }
}