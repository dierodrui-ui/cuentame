# Cuéntame

Juego de mesa familiar para Google TV / Android TV (Xiaomi Mi TV Box S): un tablero de 40 casillas con preguntas para conocernos, retos, secretos y cartas Salvavidas. De 1 a 3 jugadores (Emma, Mamá y Papá). Se juega con el mando.

## Instalar o actualizar desde Downloader

En la app **Downloader** de la tele, escribe:

```
https://github.com/dierodrui-ui/cuentame/releases/latest/download/cuentame.apk
```

Cada vez que se sube un cambio, GitHub compila una versión nueva automáticamente (pestaña *Actions*) y la publica en *Releases*. Se instala encima de la anterior.

## Dónde está cada cosa

- `app/src/main/assets/index.html`: el juego entero (preguntas, tablero, cartas y sonidos).
- `app/src/main/assets/fonts/`: fuentes Fredoka, Fraunces y Quicksand (licencia OFL, en `licenses/`).
- `app/src/main/java/.../MainActivity.java`: la app de Android que muestra el juego a pantalla completa y gestiona el botón Atrás del mando.
