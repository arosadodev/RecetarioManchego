 # Reflexión sobre el proyecto: Recetario de Cocina Manchego

## 1. ¿Por qué es importante reutilizar bloques de UI en lugar de duplicar código?

Porque en esta práctica los mismos bloques (`BloqueFoto`, `BloqueResumen`, `BloqueIngredientes`, `BloquePasos` y `BotonFavorito`) se usan en varios sitios a la vez. La foto sale en la tarjeta de la lista y en la ficha, el botón de favoritos aparece tanto en cada tarjeta como en la barra superior de la ficha, y toda la parte de `ContenidoReceta` se usa en vertical y en horizontal.

Si hubiéramos copiado y pegado el código en cada sitio, cualquier cambio pequeño en uno de ellos lo tendríamos que aplicar en todos lados, y eso acaba provocando fallos humanos y desajustes visuales.

## 2. ¿Qué ocurre si giras el dispositivo estando en la ficha de una receta? ¿Se pierde el estado? ¿Por qué?

Cuando giras el móvil o el emulador (`Ctrl + F11`) dentro de una receta, no se pierde nada: solo cambia la disposición de la pantalla (de vertical a horizontal o viceversa), sigue abierta la misma receta y, si vuelves a la lista, tanto la tarjeta que habías expandido como las recetas marcadas como favoritas siguen ahí.

Esto pasa porque al girar la pantalla Android destruye y vuelve a crear la `MainActivity`, pero `RecetasViewModel` está ligado al ciclo de vida de la Activity a nivel superior y no se destruye al cambiar de orientación, así que conserva todos los estados (`expandidaId` y la lista con el campo `favorita`).

## 3. ¿Cómo se aplica UDF en este proyecto? Identifica los tres niveles: ViewModel, pantalla y bloques reutilizables.

En este proyecto el UDF hace que los datos bajen siempre desde arriba hacia los componentes visuales, y que las acciones del usuario suban en forma de eventos (lambdas) sin que los componentes pequeños modifiquen nada por su cuenta:

- **ViewModel (`RecetasViewModel`):** Es el que guarda los datos reales en `StateFlow` (`recetas` y `expandidaId`) y expone las funciones que aplican los cambios de forma inmutable (`alternarExpandida` y `alternarFavorita` usando `copy()`).
- **Pantallas (`ListaRecetasScreen` y `FichaRecetaScreen`):** Conectan el estado con la interfaz. `ListaRecetasScreen` lee los `StateFlow` del ViewModel con `collectAsStateWithLifecycle()`, aplica el filtro local de búsqueda y pasa los datos hacia abajo. Cuando el usuario pulsa algo, se manda el evento hacia arriba (`onAlternar`, `onAlternarFavorita`, `onVerFicha` o `onVolver`) para que el ViewModel actualice el estado.
- **Bloques reutilizables (`TarjetaReceta`, `BotonFavorito`, `BloqueFoto`, `BloqueResumen`, `BloqueIngredientes`, `BloquePasos`):** Son totalmente sin estado. No saben ni que existe un `ViewModel` ni un `NavController`. Solo reciben los datos para mostrarlos y, si el usuario pulsa la tarjeta, el corazón o el botón de ver receta completa, ejecutan el evento que les han pasado por parámetro.

## 4. Sobre el buscador (Mejora 2): ¿Por qué aquí el texto se guarda con `rememberSaveable` y no en el `ViewModel`? ¿Qué cambiaría si estuviera en el `ViewModel`?

Se guarda con `rememberSaveable` porque es un estado exclusivo de la pantalla de lista (lo demás no lo necesita) y así aunque gires o entres a la ficha se queda igual. Si estuviera en el `ViewModel`, el texto de búsqueda se compartiría en toda la aplicación, hasta en la ficha de una receta.
