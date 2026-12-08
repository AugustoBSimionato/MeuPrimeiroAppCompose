package com.augusto.meuprimeiroappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.augusto.meuprimeiroappcompose.ui.component.ChooseMyFavoriteHeroScreen
import com.augusto.meuprimeiroappcompose.ui.component.HelloContent
import com.augusto.meuprimeiroappcompose.ui.component.modifier_demo.InteractionPropertiesDemo
import com.augusto.meuprimeiroappcompose.ui.theme.MeuPrimeiroAppComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeuPrimeiroAppComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    HelloContent(modifier = Modifier.padding(innerPadding))
//                    InteractionPropertiesDemo(
//                        modifier = Modifier
//                            .padding(innerPadding)
//                    )
                    ChooseMyFavoriteHeroScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
