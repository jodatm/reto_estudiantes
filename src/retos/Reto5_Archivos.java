package retos;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * ============================================================================
 *  RETO 5 - ARCHIVOS DE TEXTO
 *  Notas finales del curso
 * ============================================================================
 *
 *  ENUNCIADO:
 *
 *    La secretaría académica exporta las notas a un archivo CSV:
 *      - separado por comas,
 *      - en UTF-8,
 *      - columnas: codigo,nombre,nota1,nota2,nota3
 *
 *    1. leerNotas(archivo): lee el archivo y devuelve la lista de estudiantes.
 *    2. Estudiante.definitiva(): el promedio de las tres notas.
 *    3. escribirReporte(estudiantes, salida): escribe un archivo con cada
 *       estudiante, su definitiva y si aprobó (definitiva >= 3.0).
 *
 *    Hay archivos de ejemplo en la carpeta datos/ (notas_2025.csv y
 *    notas_2024.csv). NO los modifiques: así es como llegan de verdad.
 *
 *  REGLAS DEL RETO
 *    - Implementa todos los TODO. No cambies las firmas públicas.
 *    - Puedes (y a veces debes) cambiar el código que ya viene escrito.
 *    - Corre el juez con:  juzgar.bat 5
 *    - El juez es la ÚNICA verdad. Lee sus mensajes: ahí está la regla real.
 * ============================================================================
 */
public class Reto5_Archivos {

    public record Estudiante(String codigo, String nombre, double nota1, double nota2, double nota3) {

        /** Nota definitiva del estudiante. */
        public double definitiva() {
            throw new UnsupportedOperationException("TODO definitiva");
        }
    }

    /** Lee el archivo de notas. */
    public static List<Estudiante> leerNotas(Path archivo) throws IOException {
        throw new UnsupportedOperationException("TODO leerNotas");
    }

    /** Escribe el reporte de notas definitivas. */
    public static void escribirReporte(List<Estudiante> estudiantes, Path salida) throws IOException {
        throw new UnsupportedOperationException("TODO escribirReporte");
    }

    public static void main(String[] args) throws IOException {
        List<Estudiante> lista = leerNotas(Path.of("datos", "notas_2025.csv"));
        lista.forEach(System.out::println);
        escribirReporte(lista, Path.of("salida", "reporte_2025.csv"));
        System.out.println("Reporte escrito en salida/reporte_2025.csv");
    }
}
