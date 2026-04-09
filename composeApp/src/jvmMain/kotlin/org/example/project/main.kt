import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application


enum class Pantalla { EJ1, EJ2, EJ3, EJ4, EJ5, EJ6 }


@Composable
@Preview
fun App() {
    var pantalla by remember { mutableStateOf<Pantalla?>(null) }


    if (pantalla == null) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Menú de Ejercicios", style = MaterialTheme.typography.h5)
            Pantalla.values().forEach {
                Button(onClick = { pantalla = it }, modifier = Modifier.padding(4.dp)) {
                    Text(it.name)
                }
            }
        }
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { pantalla = null }) { Text("Volver al menú") }
            Spacer(Modifier.height(16.dp))
            when (pantalla) {
                Pantalla.EJ1 -> Ejercicio1()
                Pantalla.EJ2 -> Ejercicio2()
                Pantalla.EJ3 -> Ejercicio3()
                Pantalla.EJ4 -> Ejercicio4()
                Pantalla.EJ5 -> Ejercicio5()
                Pantalla.EJ6 -> Ejercicio6()
                null -> {}
            }
        }
    }
}


@Composable
fun Ejercicio1() {
    Text("Al hacer clic, cambiamos el texto del botón")
    var miTexto by remember { mutableStateOf("Hazme click") }
    Button(onClick = {miTexto = "Cambie"} ){
        Text(miTexto)
    }
}


@Composable
fun Ejercicio2() {

    Text("Podemos visualizar o no un texto")
    var mostrar by remember { mutableStateOf(false) }
    Row( horizontalArrangement = Arrangement.spacedBy(20.dp) ) {
        Button(onClick = {mostrar = true} ){
            Text("Mostrar")
        }
        Button(onClick = {mostrar = false}){
            Text("No mostrar")
        }
    }
    if(mostrar){
        Text("Este texto se mostrara caso se pulse el boton adecuado")
    }

}


@Composable
fun Ejercicio3() {

    var pantalla by remember { mutableStateOf(0) }

    if(pantalla == 0){
        Text("Experimentamos creando una especie de submenu basado en botones")

        Row(horizontalArrangement = Arrangement.spacedBy(15.dp) ) {
            Button(onClick = {pantalla = 1}){
                Text("Opcion 1")
            }
            Button(onClick = {pantalla = 2}){
                Text("Opcion 2")
            }
        }
    }else if(pantalla == 1){
        Text("Este es el submenu de la opcion 1")
        Button(onClick = {pantalla = 0 }){
            Text("Volver")
        }
    }else if(pantalla == 2){
        Text("Este es el submenu de la opcion 2")
        Button(onClick = {pantalla = 0 }){
            Text("Volver")
        }
    }
}


@Composable
fun Ejercicio4() {

    var numero by remember { mutableStateOf(0) }

    Text("Típico ejemplo de incremento de contador")

    Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
        Button(onClick = {numero++}){
            Text("Incrementar")
        }
        Button(onClick = {numero = 0}){
            Text("Reiniciar")
        }
    }
    Text("Valor: $numero")

}


@Composable
fun Ejercicio5() {
    var nombre by remember { mutableStateOf("") }
    var myBool by remember { mutableStateOf(false) }
    Text("Practicamos con el TextField")
    Text("Introduce tu nombre")
    TextField(value = nombre, onValueChange = {newValue -> nombre = newValue})
    Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
        Button(onClick = {myBool = true}){
            Text("Saludar")
        }
        Button(onClick = {
            myBool = false
            nombre = ""
        }){
            Text("Resetear nombre")
        }
    }
    if(myBool){
        Text("Hola $nombre")
    }



}


@Composable
fun Ejercicio6() {
    var marcado by remember { mutableStateOf(false) }
    var simbolo by remember { mutableStateOf("\u2714") }

    Column {
        Text("Dibujamos un tablero de 3x3...")

       for (i in 0 until 3){
           Row {
               for(j in 0 until 3){
                   Column {
                       Box(
                           modifier = Modifier
                               .size(60.dp)
                               .border(1.dp, Color.Black)
                               .clickable { marcado = true },
                           contentAlignment = Alignment.Center
                       ) {
                           if (marcado) {
                               Text(simbolo)
                           }
                       }
                   }
               }
           }
       }
    }
}


fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Ejercicios Compose Desktop") {
        App()
    }
}