# Competencia de programación en Java con IA generativa

Seis retos, uno por tema. Cada reto es un archivo Java en `src/retos/` con un
enunciado y métodos marcados con `TODO`. Ustedes **deben** resolverlos usando IA
generativa (ChatGPT, Claude, Gemini, Copilot... la que quieran).

| Reto | Archivo | Tema |
|------|---------|------|
| 1 | `src/retos/Reto1_POO.java` | Programación orientada a objetos |
| 2 | `src/retos/Reto2_InterfazGrafica.java` | Interfaces gráficas (Swing) |
| 3 | `src/retos/Reto3_EstructurasDatos.java` | Pilas, colas y diccionarios |
| 4 | `src/retos/Reto4_Excepciones.java` | Excepciones |
| 5 | `src/retos/Reto5_Archivos.java` | Archivos de texto |
| 6 | `src/retos/Reto6_MCP.java` | MCP (Model Context Protocol) |

## Advertencia

Los enunciados son como los de la vida real: **incompletos, ambiguos y a veces
equivocados**. El código que "ya funciona" puede no funcionar. Si le pegan el
archivo a la IA y le dicen "resuélvelo", lo más probable es que el juez la
repruebe.

El trabajo de ustedes es:

1. Correr el juez y **leer** sus mensajes (cada falla dice qué probó, qué esperaba,
   qué obtuvo y la **REGLA** real).
2. **Corregir las instrucciones** que le dan a la IA con lo que aprendieron.
3. **Revisar y modificar el código** que la IA genera (y el que ya venía).
4. Repetir hasta tener todo en verde.

## Cómo correr el juez

Necesitan **Java 17 o superior** (`java -version`).

Desde la carpeta del proyecto (en PowerShell o CMD):

```
.\juzgar.bat          (todos los retos)
.\juzgar.bat 3        (solo el reto 3)
.\juzgar.bat 1 4      (retos 1 y 4)
```

En Mac/Linux: `./juzgar.sh` (igual con los números).

Cada prueba sale como:

- `[OK]` pasó.
- `[FALLA]` no cumple la regla (lean la REGLA).
- `[TODO]` no está implementado.
- `[ERROR]` su código lanzó una excepción inesperada (dice el archivo y la línea).
- `[TIEMPO]` tardó más de 10 s (¿ciclo infinito?).

Cada vez que corren el juez se guarda el resultado con fecha y hora en
`historial_juez.txt`.

## Reglas de la competencia

1. Solo se modifican los archivos de `src/retos/`. **No** se toca `src/juez/`,
   `lib/`, `datos/` ni los scripts.
2. **No se pueden cambiar las firmas públicas** (nombres de clases, métodos,
   parámetros y tipos de retorno): el juez las usa. Si no compila, son 0 puntos.
   (Excepción: en el reto 4 sí pueden cambiar de quién hereda cada excepción.)
3. Prohibido "engañar" al juez (detectar que es el juez, devolver respuestas
   quemadas para sus casos, etc.).
4. Lleven una **bitácora** en `bitacora.md` en la raíz del proyecto: para cada
   reto, los prompts que usaron, qué respondió mal la IA y qué tuvieron que
   corregir a mano. La bitácora también se califica.
5. Gana quien tenga más puntos en el juez; en empate, la mejor bitácora y luego el
   menor tiempo.

## Consejos

- Antes de pedirle código a la IA, pásale **toda** la información: el enunciado,
  las reglas que el juez les mostró y las firmas que no se pueden cambiar.
- Desconfíen del código que "ya funciona" y de las "notas del cliente".
- Una IA que suena muy segura también se equivoca. Lean lo que generó.
- Para ver la interfaz del reto 2, ejecuten su `main` (en VS Code: botón *Run*).
