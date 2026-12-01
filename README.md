# Compilador – Grupo 7 (APLICARDESCUENTO)

Trabajo Práctico Integrador de **Teoría de la Computación I** – Universidad Nacional de Luján – 2026.

**Integrantes:** Ávila Tobías, Echeverría Crenna Gonzalo, López Becerra Tomás, Buzzo Rocco.

- **Primera entrega:** analizador léxico con JFlex e interfaz gráfica que funciona como IDE.
- **Segunda entrega:** analizador sintáctico con Java CUP, que muestra las reglas que reconoce el parser.

El proyecto está en la carpeta [`compilador-grupo7`](compilador-grupo7). La documentación completa está en su [README](compilador-grupo7/README.md).

## Cómo ejecutarlo

Requiere Java 8 o superior. Desde la raíz del repositorio:

```
cd compilador-grupo7
java -jar Compilador.jar
```

En la ventana: **Abrir** `prueba.txt` y presionar **Compilar** (F5). El resultado se ve en las pestañas **Tokens y errores**, **Reglas sintácticas** y **Tabla de símbolos**.

También se puede compilar por consola, sin abrir la ventana:

```
java -jar Compilador.jar prueba.txt
```

## Material de la entrega

| Archivo | Descripción |
| --- | --- |
| [`Lexico.flex`](compilador-grupo7/src/compilador/Lexico.flex) | Especificación JFlex del analizador léxico |
| [`Sintactico.cup`](compilador-grupo7/src/compilador/Sintactico.cup) | Especificación Java CUP del analizador sintáctico |
| [`prueba.txt`](compilador-grupo7/prueba.txt) | Pruebas generales, incluye el tema APLICARDESCUENTO |
| [`ts.txt`](compilador-grupo7/ts.txt) | Tabla de símbolos generada al compilar `prueba.txt` |
| [`src/compilador`](compilador-grupo7/src/compilador) | Código fuente |
| [`Compilador.jar`](compilador-grupo7/Compilador.jar) | JAR ejecutable |
| [`prueba_errores.txt`](compilador-grupo7/prueba_errores.txt) | Casos de error léxico |
| [`pruebas_lexicas`](compilador-grupo7/pruebas_lexicas) | Un archivo por cada error léxico |
| [`pruebas_sintacticas`](compilador-grupo7/pruebas_sintacticas) | Casos de error sintáctico y semántico |
| [`GLC.md`](compilador-grupo7/GLC.md) | Gramática libre de contexto (55 reglas) |
| [`Especificacion_Grupo7.pdf`](compilador-grupo7/Especificacion_Grupo7.pdf) | Especificación del lenguaje |

## Tema especial: APLICARDESCUENTO

Recibe un porcentaje y una lista de precios, y muestra cada precio con el descuento aplicado:

```
APLICARDESCUENTO(27, [500, 305, 79.4, 10])
```

```
Precio 1: 500 - 500*27/100 = 365
Precio 2: 305 - 305*27/100 = 222.65
Precio 3: 79.4 - 79.4*27/100 = 57.96
Precio 4: 10 - 10*27/100 = 7.3
```

## Manejo de errores

La compilación se corta en el primer error, que se informa con su línea.

| Error | Comportamiento |
| --- | --- |
| Léxico | Se corta y no se realiza el análisis sintáctico |
| Sintáctico (por ejemplo, lista vacía) | Se corta el análisis |
| Semántico (porcentaje fuera de 0 a 100) | Se corta el análisis |
