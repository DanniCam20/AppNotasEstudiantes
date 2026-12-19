# 📚 Notas Estudiantes

Aplicación móvil desarrollada en **Kotlin** y **Jetpack Compose** para calcular el promedio académico de estudiantes a partir de tres calificaciones en una escala de **1.0 a 5.0**.

---

## ✨ Funcionalidades

- **Registro de estudiantes:** Permite ingresar el nombre del estudiante y tres notas individuales.
- **Validación de datos:**
  - Verifica que el campo de nombre no esté vacío.
  - Comprueba que las tres calificaciones sean valores numéricos válidos.
  - Restringe el rango de las notas entre `1.0` y `5.0`, mostrando mensajes de error claros en pantalla.
- **Cálculo automático:** Obtiene el promedio de las tres notas y lo formatea a **dos decimales**.
- **Historial en pantalla:** Lista dinámicamente los estudiantes registrados junto con su nota final mediante una lista desplazable (`LazyColumn`).
- **Limpieza automática:** Reinicia los campos del formulario tras cada registro exitoso.

---

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Kotlin
- **Interfaz de usuario:** Jetpack Compose & Material Design 3 (`Material3`)
- **Gestión de estado:** `remember`, `mutableStateOf` y `mutableStateListOf`
- **Entorno de desarrollo:** Android Studio

---

## 📂 Estructura del código

El proyecto está organizado dentro del paquete `com.example.notasestudiantes`:

- `MainActivity`: Punto de entrada de la aplicación que configura el tema Material y carga la pantalla principal.
- `Estudiante`: `data class` que modela cada registro con `nombre` y `notaFinal`.
- `AppNotasScreen()`: Función `@Composable` principal que contiene el estado, las reglas de validación, la lógica de cálculo y los componentes visuales.

---

## 🚀 Cómo ejecutar el proyecto

1. Clona este repositorio en tu computadora:
   ```bash
   git clone https://github.com/DanniCam20/AppNotasEstudiantes
