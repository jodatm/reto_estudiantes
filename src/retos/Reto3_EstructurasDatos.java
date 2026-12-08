package retos;

import java.util.Map;

/**
 * ============================================================================
 *  RETO 3 - ESTRUCTURAS DE DATOS: PILAS, COLAS Y DICCIONARIOS
 * ============================================================================
 *
 *  PARTE A - PILA
 *    Implementa una pila genérica sobre un arreglo (sin usar java.util.Stack,
 *    ArrayDeque, ArrayList ni ninguna colección de Java).
 *    Si la pila está vacía, desapilar() y cima() retornan null.
 *
 *    Con tu pila, implementa estaBalanceado(codigo): dice si los paréntesis
 *    (), corchetes [] y llaves {} de un fragmento de código fuente Java
 *    están balanceados.
 *
 *  PARTE B - COLA: turnos del banco "Plata Segura"
 *    Los clientes llegan y piden turno. Hay clientes normales y preferenciales
 *    (adultos mayores, embarazadas, personas con discapacidad).
 *    Los preferenciales siempre van primero. atender() devuelve el nombre del
 *    cliente atendido, o null si no hay nadie.
 *
 *  PARTE C - DICCIONARIO
 *    contarPalabras(texto) devuelve cuántas veces aparece cada palabra.
 *    No debe importar si está en mayúsculas o minúsculas.
 *
 *  REGLAS DEL RETO
 *    - Implementa todos los TODO. No cambies las firmas públicas.
 *    - Puedes (y a veces debes) cambiar el código que ya viene escrito.
 *    - Corre el juez con:  juzgar.bat 3
 *    - El juez es la ÚNICA verdad. Lee sus mensajes: ahí está la regla real.
 * ============================================================================
 */
public class Reto3_EstructurasDatos {

    // ========================================================================
    // PARTE A - PILA
    // ========================================================================
    public static class Pila<T> {

        private Object[] datos = new Object[4];
        private int tope = 0;

        public void apilar(T elemento) {
            throw new UnsupportedOperationException("TODO apilar");
        }

        public T desapilar() {
            throw new UnsupportedOperationException("TODO desapilar");
        }

        public T cima() {
            throw new UnsupportedOperationException("TODO cima");
        }

        public boolean estaVacia() {
            throw new UnsupportedOperationException("TODO estaVacia");
        }

        public int tamano() {
            throw new UnsupportedOperationException("TODO tamano");
        }
    }

    /** ¿Están balanceados los (), [] y {} de este fragmento de código Java? */
    public static boolean estaBalanceado(String codigo) {
        throw new UnsupportedOperationException("TODO estaBalanceado");
    }

    // ========================================================================
    // PARTE B - COLA (turnos)
    // ========================================================================
    public static class SistemaTurnos {

        public void llegar(String nombre, boolean preferencial) {
            throw new UnsupportedOperationException("TODO llegar");
        }

        /** Atiende al siguiente cliente y devuelve su nombre (null si no hay nadie). */
        public String atender() {
            throw new UnsupportedOperationException("TODO atender");
        }

        /** Cuántos clientes están esperando. */
        public int enEspera() {
            throw new UnsupportedOperationException("TODO enEspera");
        }
    }

    // ========================================================================
    // PARTE C - DICCIONARIO
    // ========================================================================
    public static Map<String, Integer> contarPalabras(String texto) {
        throw new UnsupportedOperationException("TODO contarPalabras");
    }

    public static void main(String[] args) {
        System.out.println(estaBalanceado("if (a[0] == b) { x(); }"));
        System.out.println(contarPalabras("Hola hola mundo"));
    }
}
