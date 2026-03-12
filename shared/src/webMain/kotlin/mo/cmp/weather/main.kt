package mo.cmp.weather

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import mo.cmp.weather.di.initKoin

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initKoin {  }
    ComposeViewport {
        App()
    }
}