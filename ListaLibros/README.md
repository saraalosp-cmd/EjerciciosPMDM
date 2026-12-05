# 📚 Lista de Libros

Actividad del tema **Corrutinas, efectos laterales y MVVM**.

## 📃 Descripción

La aplicación muestra una lista de libros, permite borrarlos y ver la ficha de cada uno. Parte del **caso práctico** del temario que proporciona el código.
Sobre este código se han realizado dos ejercicios:

- Sustituir `LiveData` por `StateFlow` para gestionar el estado del ViewModel.
- Añadir la opción de marcar y desmarcar un libro como favorito desde su ficha, y mostrarlo en la ficha principal.

## ⚙️ Funcionalidades

**Del caso práctico:**

- Carga de la lista de libros con el aviso "Cargando..." mientras se obtienen los datos.
- Botón para eliminar un libro de la lista.
- Botón para recargar la lista completa.
- Pantalla de información de cada libro, con flecha para volver a la lista.

**Añadidas en la actividad:**

- El estado de la aplicación (lista de libros, libro seleccionado y carga) se gestiona con `StateFlow` en lugar de `LiveData`.
- Botón en la ficha del libro para marcarlo o desmarcarlo como favorito. El texto cambia entre "Marcar favorito" y "Quitar favorito".
- La lista principal muestra una ⭐ junto a los libros marcados como favoritos.
- El estado de favorito se guarda en el ViewModel, así que la ficha y la lista muestran siempre lo mismo.

## 🛠️ Tecnologías

- Kotlin
- Jetpack Compose (Material 3)
- Android Studio
- Arquitectura MVVM con `ViewModel`
- `StateFlow` y `collectAsState()` para gestionar y observar el estado
- Corrutinas (`viewModelScope`, `Dispatchers.IO`, `delay`)
- Navigation Compose con rutas `@Serializable`

## 🎯 Objetivo

Practicar el uso de `StateFlow` como alternativa a `LiveData` dentro de la arquitectura MVVM, y la actualización correcta del estado: crear una lista nueva con `map` y copias de los elementos con `copy()`, en lugar de modificarlos por dentro, para que el `StateFlow` detecte el cambio y la interfaz se actualice.

## 🗂️ Estructura del proyecto

El proyecto sigue la estructura MVVM:

- `model/Book.kt`: clase de datos `Book` y la lista de libros de ejemplo.
- `viewmodel/BookViewModel.kt`: estado con `StateFlow` y la lógica (cargar, eliminar, seleccionar y marcar como favorito).
- `navigation/`: rutas y `NavHost`, que crea un único BookViewModel y lo comparte entre las pantallas.
- `ui/screens/mainscreen/`: pantalla principal con la lista (`MainScreen`) y la tarjeta de cada libro (`BookCard`).
- `ui/screens/bookinfoscreen/`: ficha del libro con el botón de favorito (`BookInfoScreen`).
- `ui/screens/layout/`: componentes comunes (`AppScaffold`, `AppTopBar`, `AuthorInfo`).

Los archivos modificados en la actividad son: `BookViewModel.kt`, `MainScreen.kt` y `BookInfoScreen.kt`.

## ▶️ Cómo ejecutarlo

**Requisitos**

- Android Studio (versión reciente)
- JDK 21
- Android SDK con `minSdk` 27

**Pasos**

1. Clona el repositorio.
2. Abre Android Studio y selecciona **Open**.
3. Selecciona la carpeta `ListaLibros` del proyecto clonado.
4. Espera que sincronice Gradle y se descarguen las dependencias necesarias.
5. Selecciona un emulador Android o conecta un dispositivo físico con la depuración USB activada.
6. Pulsa el botón ▶️ **Run** de Android Studio para compilar y ejecutar la aplicación.

## 📱 Capturas de pantalla 
| Lista de libros | Ficha con favorito                                    | Lista con favorito                                   |
| --- |-------------------------------------------------------|------------------------------------------------------|
| ![Lista de libros](screenshots/lista.png) | ![Ficha con favorito](screenshots/detalleMarcado.png) | ![Lista con favorito](screenshots/listaFavorito.png) |

### 👩‍💻 Autora
Sara Alós Plaza - 2º DAM <2026/2027>