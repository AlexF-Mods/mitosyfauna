# Mitos y Fauna (`mitosyfauna`)

Mod para Minecraft **26.3** (Fabric Loader + Fabric API, Java **25**) inspirado en los mitos y leyendas nocturnos de Colombia.

## Contenido principal

### Mitos y leyendas (Jefes nocturnos)
Cada mito cuenta con barra de jefe opcional por proximidad (configurable en `config/mitosyfauna.json`) y suelta una reliquia única al ser derrotado:
- **El Mohán (`mohan`)**: Acecha ríos y pantanos de noche. Lanza chorros de agua y puede arrebatar temporalmente un ítem de tu mano (muestra un fardo robado visible y lo devuelve intacto al caer). Suelta el **Amuleto del Mohán**.
- **La Patasola (`patasola`)**: Acechadora de bosques densos (aparece también bajo copas de árboles oscuros) que salta sobre una sola pierna y emite sonidos direccionales detrás de ti para desorientarte antes de atacar. Suelta la **Garra de la Patasola**.
- **La Llorona (`llorona`)**: Espectro nocturno de riberas y bosques oscuros (aparece también bajo el dosel del bosque) con llantos direccionales lejanos y ondas de lamento que aplican Oscuridad y Lentitud. Suelta la **Lágrima de la Llorona**.
- **El Sombrerón (`sombreron`)**: Fantasma de un viejo arriero, con cara de calavera, poncho de rayas, farol y velas en el sombrero, que merodea caminos nocturnos, persigue a quienes viajan en montura o lo miran fijamente, se teletransporta a tu espalda y encabrita o desmonta caballos cercanos. Suelta el **Sombrero del Sombrerón**.
- **La Madremonte (`madremonte`)**: El monte hecho mujer, con falda de hojas, cara de madera y un tucán en el sombrero. Es lenta, pero te sujeta con raíces y te hace perder el rumbo. Suelta la **Orquídea de la Madremonte**, que hace crecer los cultivos y retoños a tu alrededor (cada 60 s).
- **El Silbón (`silbon`)**: Llanero flaco y encorvado que carga los huesos de su padre. Su silbido suena al lado cuando está lejos, y lejos cuando está cerca. Golpea más fuerte a quien ya viene herido. Suelta el **Fémur del Silbón**, un arma que hace lo mismo (7 de daño, hasta 75 % más).
- **La Candileja (`candileja`)**: La abuela castigada que rueda por los caminos en una olla de barro rota y encendida, con dos ollitas dando vueltas. Se lanza rodando y te prende fuego, pero nunca quema el terreno. El agua le hace daño. Suelta la **Brasa de la Candileja**, que da resistencia al fuego y enciende a los monstruos cercanos (cada 25 s).
- **El Hombre Caimán (`hombre_caiman`)**: El pescador del Magdalena que tomó una pócima para espiar y no pudo volver a ser hombre. Nada rápido y bucea. Al morder te agarra, te arrastra al agua y gira contigo; te suelta si te alejas de golpe, por ejemplo con una perla. Suelta el **Frasco del Caimán**, que por 30 segundos te hace fuerte, resistente y veloz en el agua, pero lento en tierra (cada 90 s).

### El acecho
Los mitos ya no aparecen de la nada. De noche, en la superficie y en el bioma de un mito, puede empezar un **acecho**: durante unos 30 segundos se oyen señales cada vez más cerca y queda un rastro en el suelo. Después llega el mito, y se va al amanecer. No ocurre en creativo, en pacífico ni con `spawn_monsters` apagado.

Cada leyenda dice cómo librarse. La protección sirve durante el acecho y también con el mito delante, **hasta que lo golpeas**: entonces la ignora 20 segundos.

| Mito | Dónde | Señales | Qué lo ahuyenta |
|---|---|---|---|
| **El Mohán** | Ríos y pantanos | Risa, burbujas y pies mojados | Echar tabaco, aguardiente o chirrinchi al agua, a menos de 12 bloques. Deja pescado a cambio y devuelve lo robado |
| **La Patasola** | Bosques y junglas | Una mujer que llama y huellas de un solo pie | Un animal domesticado a menos de 10 bloques |
| **La Llorona** | Ríos, pantanos y bosque oscuro | Llanto y pies descalzos | Una vela encendida a menos de 5 bloques |
| **La Madremonte** | Bosques y junglas, **de día o de noche**, a quien tala 48 troncos de árboles vivos | Los pájaros se callan, crujidos y huellas de raíz | Tres retoños sembrados a menos de 6 bloques |
| **El Silbón** | Llanuras y sabanas, a quien va de viaje | Un silbido que engaña con la distancia y pies descalzos | Un perro domesticado a menos de 10 bloques, o llevar ají (`gastronomia`) |
| **La Candileja** | Llanuras y sabanas, a quien va de viaje | Ollas que ruedan y brasas en el camino | Gritarle: un mensaje en el chat en mayúsculas o con «!». El eco dura 10 segundos |
| **El Hombre Caimán** | Ríos, playas y pantanos | Un hombre que tararea, chapoteo y huellas de caimán | Soltar pan a menos de 12 bloques, o queso, pandebono, buñuelo o arepa (`gastronomia`). Se lo come |
| **El Sombrerón** | Llanuras, sabanas y bosques | Cascos, espuelas, silbido y velas en el camino | Llevar su sombrero, el vueltiao o un casco de cuero |

| Ítem | Receta | Uso |
|---|---|---|
| **Tabaco** (2) | 2 algas secas + papel | Ofrenda para el Mohán |
| **Vela de ánimas** | Vela + hueso + carne podrida | Clic derecho de noche al aire libre: llama a uno de los mitos del lugar. Si nadie responde, no se gasta |

La Madremonte no llega por azar: solo cobra los troncos talados, y las vigas de una casa no cuentan. Si al ir a cobrar encuentra tres retoños cerca de ti, te perdona. La vela de ánimas también puede llamarla.

Los biomas (`haunted_by/<mito>`), las ofrendas (`mohan_offerings`), la comida del Hombre Caimán (`caiman_food`), los sombreros (`sombreron_hats`) y lo que espanta al Silbón (`silbon_repellents`) son etiquetas, y el regalo del Mohán es la tabla `gameplay/mohan_gift`: todo se cambia con un datapack.

### Guaridas

| Lugar | Dónde | Qué hay |
|---|---|---|
| **Cueva del Mohán** (`mohan_cave`) | Ríos y pantanos | Una roca con cara y cuernos: se entra por la boca. Pozo, campamento de un pescador con su cuaderno y tabaco, y el tesoro al fondo |
| **Casa abandonada** (`abandoned_house`) | Bosques, llanuras y praderas | La casa de la Llorona: cuna vacía, diario, velas apagadas, un mechero en el barril y el baúl junto a la cuna |

Abrir o romper el tesoro por primera vez **despierta a su dueño, a cualquier hora**: hay unos 30 segundos para huir, pelear o usar su protección, y aparece dentro del lugar. Los libros cuentan cuál es. No pasa nada en creativo ni en pacífico. Para encontrarlos con comandos: `/locate structure mitosyfauna:mohan_cave`.

Solo se generan en terreno nuevo. Las estructuras y sus datos salen de `python3 tools/build_lairs.py`; los biomas son las etiquetas `has_structure/<lugar>`.

### Logros

Hay 16, en su propia pestaña, visible desde que entras al mundo. Cada uno dice dónde está un mito y qué lo calma, así que sirven de guía. Los dos difíciles piden calmar a los ocho mitos y vencerlos a todos.

## Fauna y comercio

Desde la 2.0.0 este mod es solo mitos y reliquias. Lo demás vive en mods independientes y opcionales:

| Contenido | Mod |
|---|---|
| Chigüiro, oso de anteojos, cóndor, rana dardo, plumas, toxina y dardos | `faunacriolla` |
| Pesos, tendero, vendedor ambulante, ruana y sombrero vueltiao | `comerciocriollo` (con él, los mitos sueltan pesos) |
| Mango biche, lulo, maracuyá y café campesino | `gastronomia` 1.1.0+ |

Los mundos con ese contenido lo conservan si se instala el mod correspondiente. **Sin él se pierde al cargar el mundo**: haz una copia antes de actualizar.

## Configuración
El archivo `config/mitosyfauna.json` se crea automáticamente al iniciar y permite activar/desactivar barras de jefe, sonidos direccionales, robo del Mohán, susto de monturas del Sombrerón, despiste de la Madremonte (`enableMadremonteDisorientation`), agarre del Hombre Caimán (`enableCaimanDeathRoll`), puntos de vida de cada jefe y radio de los sonidos direccionales.

| Clave | Por defecto | Rango | Qué hace |
|---|---|---|---|
| `hauntingChance` | 0.1 | 0–1 | Probabilidad de acecho cada 30 s para quien cumple las condiciones; 0 los apaga todos, también el de la Madremonte (la vela de ánimas sigue sirviendo) |
| `minutesBetweenHauntings` | 15 | 1–1440 | Minutos mínimos entre dos acechos al mismo jugador |
| `logsToAngerMadremonte` | 48 | 0–4096 | Troncos talados que hacen venir a la Madremonte; 0 para que nunca venga por eso |
| `madremonteMaxHp`, `silbonMaxHp` | 90, 70 | 20–500 | Vida de la Madremonte y del Silbón |
| `candilejaMaxHp`, `hombreCaimanMaxHp` | 60, 85 | 20–500 | Vida de la Candileja y del Hombre Caimán |

## Compilación y pruebas
```bash
./gradlew test
./gradlew build
```
