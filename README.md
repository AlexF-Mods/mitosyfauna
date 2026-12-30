# Mitos y Fauna (`mitosyfauna`)

Mod para Minecraft **26.3** (Fabric Loader + Fabric API, Java **25**) inspirado en los mitos y leyendas nocturnos de Colombia.

## Contenido principal

### Mitos y leyendas (Jefes nocturnos)
Cada mito cuenta con barra de jefe opcional por proximidad (configurable en `config/mitosyfauna.json`) y suelta una reliquia única al ser derrotado:
- **El Mohán (`mohan`)**: Acecha ríos y pantanos de noche. Lanza chorros de agua y puede arrebatar temporalmente un ítem de tu mano (muestra un fardo robado visible y lo devuelve intacto al caer). Suelta el **Amuleto del Mohán**.
- **La Patasola (`patasola`)**: Acechadora de bosques densos (aparece también bajo copas de árboles oscuros) que salta sobre una sola pierna y emite sonidos direccionales detrás de ti para desorientarte antes de atacar. Suelta la **Garra de la Patasola**.
- **La Llorona (`llorona`)**: Espectro nocturno de riberas y bosques oscuros (aparece también bajo el dosel del bosque) con llantos direccionales lejanos y ondas de lamento que aplican Oscuridad y Lentitud. Suelta la **Lágrima de la Llorona**.
- **El Sombrerón (`sombreron`)**: Fantasma de un viejo arriero, con cara de calavera, poncho de rayas, farol y velas en el sombrero, que merodea caminos nocturnos, persigue a quienes viajan en montura o lo miran fijamente, se teletransporta a tu espalda y encabrita o desmonta caballos cercanos. Suelta el **Sombrero del Sombrerón**.

## Fauna y comercio

Desde la 2.0.0 este mod es solo mitos y reliquias. Lo demás vive en mods independientes y opcionales:

| Contenido | Mod |
|---|---|
| Chigüiro, oso de anteojos, cóndor, rana dardo, plumas, toxina y dardos | `faunacriolla` |
| Pesos, tendero, vendedor ambulante, ruana y sombrero vueltiao | `comerciocriollo` (con él, los mitos sueltan pesos) |
| Mango biche, lulo, maracuyá y café campesino | `gastronomia` 1.1.0+ |

Los mundos con ese contenido lo conservan si se instala el mod correspondiente. **Sin él se pierde al cargar el mundo**: haz una copia antes de actualizar.

## Configuración
El archivo `config/mitosyfauna.json` se crea automáticamente al iniciar y permite activar/desactivar barras de jefe, sonidos direccionales, robo del Mohán, susto de monturas del Sombrerón, puntos de vida de cada jefe y radio de los sonidos direccionales.

## Compilación y pruebas
```bash
./gradlew test
./gradlew build
```
