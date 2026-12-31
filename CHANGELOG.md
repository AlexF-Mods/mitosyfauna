# Changelog

## [2.0.0] - Sin publicar
### Añadido
- La Madremonte, que viene por quien tala sin sembrar, y el Silbón, que sigue a los viajeros con un silbido que engaña. Con modelo, voces, huellas, protección, reliquia y huevo propios.
- La Candileja, que rueda por los caminos y se espanta a gritos, y el Hombre Caimán, que arrastra al agua y se contenta con pan. También con modelo, voces, huellas, protección, reliquia y huevo propios.
- Orquídea de la Madremonte, Fémur del Silbón, Brasa de la Candileja y Frasco del Caimán.
- Textos en español de España revisados.
- 16 logros que dicen dónde está cada mito y cómo calmarlo.
- Opciones `candilejaMaxHp`, `hombreCaimanMaxHp` y `enableCaimanDeathRoll`.
- Opciones `madremonteMaxHp`, `silbonMaxHp`, `enableMadremonteDisorientation` y `logsToAngerMadremonte`.
- Acechos: antes de aparecer, cada mito se anuncia con sonidos y huellas cada vez más cerca.
- Una protección por leyenda: ofrenda al Mohán, animales domesticados contra la Patasola, velas encendidas contra la Llorona y sombrero contra el Sombrerón.
- Cueva del Mohán y casa abandonada, cada una con un tesoro que despierta a su dueño y un libro que explica cómo calmarlo.
- Tabaco y vela de ánimas, que llama al mito del lugar.
- Voces propias para los mitos, con subtítulos. Ya no usan sonidos de ghast, zorro, ahogado, esqueleto ni bruja.
- Opciones `hauntingChance` y `minutesBetweenHauntings`.
### Cambiado
- Animaciones más vivas: la Patasola avanza a saltos, la Llorona flota y solloza, el Silbón ladea la cabeza al escuchar, el Sombrerón se mece y saluda, y el Mohán pisa con peso y husmea.
- Los mitos prueban varios sitios para aparecer, y así fallan menos en bosques cerrados. El Mohán y el Hombre Caimán también salen del agua.
- Todos los mitos mueven los brazos al golpear.
- Los mitos ya no se generan como un monstruo más: solo llegan por un acecho, la vela, un huevo o un comando.
- El mod queda solo con los mitos y sus reliquias. La fauna pasa a `faunacriolla`; los pesos, comerciantes y prendas, a `comerciocriollo`; las frutas y el café, a `gastronomia`. Con esos mods instalados, los mundos existentes conservan todo.
- Los mitos sueltan pesos solo si `comerciocriollo` está instalado.
- Los cuatro mitos tienen modelos, texturas y huevos nuevos, hechos desde cero, con pose de ataque y partes que brillan de noche: Llorona flotante con chal vacío, Mohán de roca y musgo, Patasola con raíces y mandíbula, y Sombrerón arriero con farol y velas.
- El Sombrerón ya no usa sonidos ni partículas de Enderman.
- `chiguiroAuraRadius`, `pesosPerEmerald` y `enableGastronomiaIntegration` se mudaron con su contenido. Sus valores se conservan en este archivo para que los otros mods los lean.
### Corregido
- La Garra de la Patasola no daba el salto a quien la usaba.
- Un mito golpeado ya no huye a mitad de la pelea cuando lo muerde el perro del jugador.
- El sombrero del Sombrerón se ve como un sombrero con ala; antes tapaba la cara de quien lo llevaba.
- Tablas de botín en el formato de 26.3: cantidades y probabilidades se ignoraban en silencio.

## [1.0.0] - 2026-11-13
### Añadido
- Cuatro especies de fauna nativa con modelos 3D, texturas y generación por biomas: Chigüiro, Oso de anteojos, Cóndor de los Andes (vuelo en círculos sobre cumbres) y Rana dardo venenosa (3 variantes).
- Cuatro mitos nocturnos con barra de jefe configurable y drops únicos: El Mohán (chorro de agua + robo temporal con indicador visual de fardo y devolución garantizada), La Patasola (saltos + audio direccional + aparición bajo copas de bosque), La Llorona (lamentos direccionales + onda de oscuridad + aparición bajo dosel boscoso) y El Sombrerón (acecho a jinetes, teletransporte y encabritamiento/desmonte de monturas).
- Dos comerciantes locales con interfaz vanilla: Tendero de barrio y Vendedor ambulante (frutas y café, incluyendo Café campesino independiente), moneda Peso colombiano, frutas exclusivas (Mango biche, Lulo, Maracuyá), prendas exclusivas de comercio (Sombrero Vueltiao con descuento dinámico por cliente y Ruana), Sombrero del Sombrerón y reliquias activas.
- Integración blanda opcional con `gastronomia`.
- Traducciones completas (`es_co`, `es_es`, `es_ar`, `es_mx`, `en_us`), recetas, tablas de botín y pruebas unitarias JUnit 5.
