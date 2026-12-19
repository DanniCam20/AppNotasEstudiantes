
package com.example.notasestudiantes

// IMPORTACIONES


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp




// CLASE DE ARRANQUE DE LA APP.

// Apartir de esta empieza a correr nuestra aplicacion.
//Se encarga de dar inicio a todo lo que declaremos en el código.

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {

                // Llama a la función que construye nuestra pantalla.
                AppNotasScreen()
            }
        }
    }
}



// Clase de datos que representa a un estudiante, podria decirce que es un modelo.
// Cada estudiante contiene un nombre y una nota final.
// a partir de esta clase se generan datos que heredan sus atributos.
data class Estudiante(
    val nombre: String,
    val notaFinal: String
)

// Este decorador indica que esta función construye una interfaz gráfica.
// Desde aqui empieza nustra clase principal, la que contiene todo lo que vemos.
// Esta es la que nuetro MAIN ejecuta al iniciar.

@Composable
fun AppNotasScreen() {


    // VARIABLES


    // Almacena el nombre ingresado por el usuario.
    // remember conserva el valor durante las recomposiciones.
    // mutableStateOf permite actualizar la interfaz cuando cambia.
    var nombre by remember {
        mutableStateOf("")
    }

    // Almacena la primera nota ingresada.
    var nota1 by remember {
        mutableStateOf("")
    }

    // Almacena la segunda nota ingresada.
    var nota2 by remember {
        mutableStateOf("")
    }

    // Almacena la tercera nota ingresada.
    var nota3 by remember {
        mutableStateOf("")
    }

    // Almacena el resultado del promedio calculado.
    var notaFinal by remember {
        mutableStateOf("")
    }

    // Lista que almacena objetos de tipo Estudiante, es decir, el modelo que se creó al inicio.
    // mutableStateListOf permite actualizar automáticamente la interfaz cuando se agregan o eliminan estudiantes.
    var estudiantes = remember {
        mutableStateListOf<Estudiante>()
    }

    // Almacena los mensajes de error de las validaciones, especificamente, el error de fuera de rango.
    // Inicialmente está vacío porque no existe ningún error.
    var mensajeError by remember {
        mutableStateOf("")
    }

    // FUNCIONES


    // Función encargada de validar las notas, calcular el promedio y registrar al estudiante.
    fun calcularPromedio() {

        // Convierte las notas de String a Double.
        // Si la conversión falla, devuelve null.
        // El operador ?: asigna 0.0 cuando el resultado es null.
        val n1 = nota1.toDoubleOrNull()
        val n2 = nota2.toDoubleOrNull()
        val n3 = nota3.toDoubleOrNull()

        if (nombre.isBlank()) {
            mensajeError = "Ingresa el nombre del estudiante"
        } else if (n1 == null || n2 == null || n3 == null) {
            mensajeError = "Ingresa las 3 notas con números válidos"
        } else if (n1 !in 1.0..5.0 || n2 !in 1.0..5.0 || n3 !in 1.0..5.0) {
            mensajeError = "El rango de notas es de 1 a 5"
        } else {
            mensajeError = ""

            // Limpia cualquier mensaje de error anterior, ocurre si todo lo del IF se cumple.
            mensajeError = ""

            // Suma las tres notas y divide el resultado entre tres.
            // esta es la formula base para la obtener la nota final.
            val promedio = (n1 + n2 + n3) / 3

            // Convierte el promedio a texto con dos decimales, le da formato de nota.
            notaFinal = "%.2f".format(promedio)

            // Crea un objeto Estudiante y lo agrega a la lista.
            estudiantes.add(
                // Aqui se ve que estamos usando el modelo que se creo al principio.
                Estudiante(
                    nombre = nombre,
                    notaFinal = notaFinal
                )
            )

            // Limpia los campos de entrada después del registro.
            nombre = ""
            nota1 = ""
            nota2 = ""
            nota3 = ""
        }





    }

    // INTERFAZ GRÁFICA


    // Column organiza todos sus elementos verticalmente, es decir, uno debajo del otro.
    Column(

        // Modifier permite configurar las propiedades visuales de cada objeto que declaremos.
        modifier = Modifier

            // Ocupa todo el espacio disponible.
            .fillMaxSize()

            // Agrega un espacio de 24 dp alrededor del contenido.
            .padding(24.dp)
    ) {

        // TÍTULO PRINCIPAL

        Text(
            // Texto que se muestra en pantalla.
            text = "Notas Estudiantes",

            // Aplica un estilo de encabezado.
            style = MaterialTheme.typography.headlineMedium,

            // Agrega un espacio de 20 dp en la parte superior.
            modifier = Modifier.padding(top = 20.dp)
        )


        // SUBTÍTULO

        Text(
            text = "Calculadora de promedio de notas"
        )


        // TEXTO INFORMATIVO

        Text(
            text = "Rango de notas: 1 - 5",

            // Establece el color gris para el texto.
            color = Color.Gray
        )


        // LÍNEA DIVISORIA
        // es una linea simple que usamos para dividir los objetos de la interfaz y tener mejor presentacion.

        HorizontalDivider(
            // Agrega un espacio alrededor de la línea.
            modifier = Modifier.padding(2.dp)
        )



        // CAMPOS DE ENTRADA DE TEXTO ------------------------------------------


        // Campo para ingresar el nombre del estudiante.
        OutlinedTextField(

            // Muestra el valor actual de la variable nombre.
            value = nombre,

            // Se ejecuta cada vez que el usuario modifica el texto.
            // it contiene el nuevo texto ingresado.
            // Actualiza la variable nombre con ese texto.
            onValueChange = { nombre = it },

            // Etiqueta que identifica el campo.
            label = { Text("Nombre Estudiante") },

            modifier = Modifier

                // Ocupa todo el ancho disponible.
                .fillMaxWidth()

                // Agrega un espacio de 5 dp alrededor de la entrada de texto.
                .padding(5.dp)
        )


        // Campo para ingresar la primera nota.
        OutlinedTextField(
            value = nota1,

            // Actualiza la variable nota1 al escribir.
            onValueChange = { nota1 = it },

            label = { Text("Nota 1") },

            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        )


        // Campo para ingresar la segunda nota.
        OutlinedTextField(
            value = nota2,

            // Actualiza la variable nota2 al escribir.
            onValueChange = { nota2 = it },

            label = { Text("Nota 2") },

            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        )


        // Campo para ingresar la tercera nota.
        OutlinedTextField(
            value = nota3,

            // Actualiza la variable nota3 al escribir.
            onValueChange = { nota3 = it },

            label = { Text("Nota 3") },

            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        )

        // BOTÓN

        Button(

            // Ejecuta la función calcularPromedio() al precionarse.
            onClick = { calcularPromedio() },

            // Hace que el botón ocupe todo el ancho.
            modifier = Modifier.fillMaxWidth()

        ) {

            // Contenido de texto que aparece dentro del botón.
            Text(
                text = "Calcular Promedio",

                // Establece el tamaño del texto.
                fontSize = 15.sp
            )
        }


        // MENSAJE DE ERROR

        // Comprueba si la variable mensajeError contiene texto, se le da un contenido si los numeros ingresados son mayores a 5.
        // Si está vacía, el componente Text no se muestra.
        if (mensajeError.isNotEmpty()) {

            Text(
                // Muestra el mensaje de error almacenado.
                text = mensajeError,

                // Establece el color rojo al texto.
                color = Color.Red,

                // Agrega un espacio de 8 dp en la parte de arriba.
                modifier = Modifier.padding(top = 8.dp)
            )
        }


        // Separa el formulario de la lista de estudiantes.
        HorizontalDivider(
            modifier = Modifier.padding(10.dp)
        )

        // LISTA DE ESTUDIANTES

        // Verifica si la lista de estudiantes está vacía.
        if (estudiantes.isEmpty()) {

            // Mensaje que se muestra cuando no existen registros.
            Text("No hay estudiantes registrados📚")

        } else {

            // LazyColumn crea una lista vertical desplazable.
            // Compone principalmente los elementos necesarios.
            // muestra la parte visible de la lista, es decir, cada registro que se hace.
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {

                // Recorre la lista estudiantes.
                // La variable estudiante representa cada objeto de tipo Estudiante dentro de la lista.
                items(estudiantes) { estudiante ->

                    // Contenedor vertical que organiza la información de cada estudiante.
                    Column(
                        modifier = Modifier

                            // Ocupa todo el ancho disponible.
                            .fillMaxWidth()

                            // Agrega un espacio alrededor del registro.
                            .padding(10.dp)
                    ) {

                        // Muestra el nombre del estudiante registrado.
                        // ${} permite incluir valores dentro del texto, es una manera practica de de invorcar una variable para ver su contenido.
                        Text(
                            text = "Estudiante: ${estudiante.nombre}",

                            // Aplica un estilo de título mediano.
                            style = MaterialTheme.typography.titleMedium
                        )


                        // Muestra la nota final del estudiante.
                        // se usa la variable notaFinal, esta es la que contiene el resultado procesado de cada nota.
                        Text(
                            text = "Nota final: ${estudiante.notaFinal}",

                            // Establece el color azul al texto donde se muestra la nota final.
                            color = Color.Blue
                        )


                        // Separa visualmente cada estudiante, lo hemos usado varias veces.
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}
