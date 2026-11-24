# Reflexión sobre el proyecto: Recetario de Cocina Manchego

## 1. ¿Por qué es importante reutilizar bloques de UI en lugar de duplicar código?

Porque en esta práctica los mismos bloques (`BloqueFoto`, `BloqueResumen`, `BloqueIngredientes` y `BloquePasos`) se usan en varios sitios a la vez. La foto sale en la tarjeta de la lista y en la ficha, y toda la parte de `ContenidoReceta` se esta en vertical y horizontal.

Si hubiéramos copiado y pegado el código en cada sitio, cualquier cambio pequeño en uno de ellos lo tendriamos que aplicar en todo, eso puede provocar fallos humanos

## 2. ¿Qué ocurre si giras el dispositivo estando en la ficha de una receta? ¿Se pierde el estado? ¿Por qué?

Cuando giras el móvil o el emulador (`Ctrl + F11`) dentro de de una receta, no sucede nada, solo cambia de orientation y sigue abierta la receta y si vuelves a la lista, la tarjeta que habías abierto sigue abierta. Lo único que cambia es la orientation

Esto pasa porque al girar la pantalla Android destruye y vuelve a crear la `MainActivity`, pero `RecetasViewModel` esta fuera de la interfaz y no se destruye al cambiar la orientation, así que conserva todos los cambios

## 3. ¿Cómo se aplica UDF en este proyecto? Identifica los tres niveles: ViewModel, pantalla y bloques reutilizables.

En este proyecto el UDF hace que los datos vayan siempre desde arriba hacia los componentes visuales, y que las acciones del usuario sean en forma de eventos sin que los componentes pequeños modifiquen nada por su cuenta:

- **ViewModel (`RecetasViewModel`):** Es el que guarda los datos reales y los muestran por ejemplo en `StateFlow` . Y recibe desde arriba las funciones que es lo que aplica los cambios
- **Pantallas (`ListaRecetasScreen` y `FichaRecetaScreen`):** Conecta todo `ListaRecetasScreen` lee los `StateFlow` del ViewModel con `collectAsStateWithLifecycle()` y pasa los datos a (`receta` y si está `expandida`). Cuando el usuario pulsa algo, se manda el evento (`onAlternar`, `onVerFicha` o `onVolver`) y se modifica el ViewModel
- **Bloques reutilizables (`TarjetaReceta`, `BloqueFoto`, `BloqueResumen`, `BloqueIngredientes`, `BloquePasos`):** Son totalmente sin estado. No saben ni que existe un `ViewModel` ni un `NavController`. Solo reciben los datos  para mostrarlos y si el usuario pulsa la tarjeta o el botón de ver receta completa, ejecutan el evento que les han pasado por parámetro.
