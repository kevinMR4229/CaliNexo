# paraExamen

Esta carpeta está pensada para copiarse dentro de:

`app/src/main/java/com/kevin/calinexo/ui/paraExamen/`

No es un proyecto Android independiente. Reutiliza las dependencias, el tema y la configuración de CaliNexo.

## Flujo

`MainActivity / ParaExamenApp -> ScaffoldExample -> NavGraphExample`

El destino inicial de `NavGraphExample` es `EmptyPathExample`, que no pinta ninguna pantalla.

El `FloatingActionButton` del `ScaffoldExample` hace:

`navigate(FormPathExample)`

Entonces aparece `FormExampleScreen`.

Al pulsar `Crear modelo`:

`FormExampleScreen -> FormExampleScreenVM.create() -> SeederExample.crear(nombre, tipo)`

## Elementos de Scaffold incluidos

- `TopAppBar`
- `NavigationBar`
- `NavigationBarItem`
- `SnackbarHost`
- `SnackbarHostState`
- `FloatingActionButton`
- `FabPosition`
- `containerColor`
- `contentColor`
- `contentWindowInsets`
- `innerPadding`

## Probarlo dentro del proyecto actual

La forma más sencilla es cambiar temporalmente el contenido de tu `MainActivity` real por:

```kotlin
setContent {
    ParaExamenApp()
}
```

e importar:

```kotlin
import com.kevin.calinexo.ui.paraExamen.ParaExamenApp
```

No hace falta cambiar el Manifest para esta forma de prueba.
