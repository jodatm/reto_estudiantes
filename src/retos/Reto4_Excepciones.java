package retos;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/**
 * ============================================================================
 *  RETO 4 - EXCEPCIONES
 *  Núcleo bancario de la cooperativa "Plata Segura"
 * ============================================================================
 *
 *  ENUNCIADO:
 *
 *    1. Cuenta: depositar y retirar. Si no hay saldo suficiente se lanza
 *       SaldoInsuficienteException. Si la cuenta está bloqueada se lanza
 *       CuentaBloqueadaException.
 *    2. transferir(origen, destino, monto): retira de una y deposita en la otra.
 *    3. procesarLote(cuentas, lineas): cada línea es "origen;destino;monto".
 *       Ejecuta las transferencias y devuelve un Resumen.
 *    4. conReintentos(...) ya está hecho (código heredado, funciona perfecto).
 *
 *    Nota del arquitecto: "dejen las excepciones como RuntimeException, así
 *    nadie tiene que escribir throws ni try/catch, es más limpio".
 *
 *  REGLAS DEL RETO
 *    - Implementa todos los TODO. No cambies las firmas públicas
 *      (sí puedes cambiar de quién hereda cada excepción).
 *    - Puedes (y a veces debes) cambiar el código que ya viene escrito.
 *    - Corre el juez con:  juzgar.bat 4
 *    - El juez es la ÚNICA verdad. Lee sus mensajes: ahí está la regla real.
 * ============================================================================
 */
public class Reto4_Excepciones {

    // ------------------------------------------------------------------------
    // Excepciones del dominio
    // ------------------------------------------------------------------------
    public static class OperacionBancariaException extends RuntimeException {
        public OperacionBancariaException(String mensaje) {
            super(mensaje);
        }
    }

    public static class SaldoInsuficienteException extends OperacionBancariaException {
        private final long faltante;

        public SaldoInsuficienteException(String mensaje, long faltante) {
            super(mensaje);
            this.faltante = faltante;
        }

        /** Cuánta plata faltó para poder hacer la operación. */
        public long getFaltante() {
            return faltante;
        }
    }

    public static class CuentaBloqueadaException extends OperacionBancariaException {
        public CuentaBloqueadaException(String mensaje) {
            super(mensaje);
        }
    }

    // ------------------------------------------------------------------------
    // Cuenta
    // ------------------------------------------------------------------------
    public static class Cuenta {
        private final String id;
        private long saldo;
        private boolean bloqueada;

        public Cuenta(String id, long saldoInicial) {
            this.id = id;
            this.saldo = saldoInicial;
        }

        public String getId() {
            return id;
        }

        public long getSaldo() {
            return saldo;
        }

        public boolean isBloqueada() {
            return bloqueada;
        }

        public void setBloqueada(boolean bloqueada) {
            this.bloqueada = bloqueada;
        }

        public void depositar(long monto) throws CuentaBloqueadaException {
            throw new UnsupportedOperationException("TODO depositar");
        }

        public void retirar(long monto) throws SaldoInsuficienteException, CuentaBloqueadaException {
            throw new UnsupportedOperationException("TODO retirar");
        }
    }

    // ------------------------------------------------------------------------
    // Operaciones
    // ------------------------------------------------------------------------
    public static void transferir(Cuenta origen, Cuenta destino, long monto) throws OperacionBancariaException {
        throw new UnsupportedOperationException("TODO transferir");
    }

    public static final class Resumen {
        private final int exitosas;
        private final List<String> errores;

        public Resumen(int exitosas, List<String> errores) {
            this.exitosas = exitosas;
            this.errores = errores;
        }

        public int getExitosas() {
            return exitosas;
        }

        public List<String> getErrores() {
            return errores;
        }
    }

    public static Resumen procesarLote(Map<String, Cuenta> cuentas, List<String> lineas) {
        throw new UnsupportedOperationException("TODO procesarLote");
    }

    // ------------------------------------------------------------------------
    // Código heredado. Funciona perfecto, lo escribió el ingeniero anterior.
    // ------------------------------------------------------------------------
    /** Ejecuta la tarea; si falla, la vuelve a intentar hasta 'intentos' veces. */
    @SuppressWarnings("finally")
    public static <T> T conReintentos(int intentos, Callable<T> tarea) throws Exception {
        Exception ultima = null;
        for (int i = 0; i < intentos; i++) {
            try {
                return tarea.call();
            } catch (Exception e) {
                ultima = e;
            } finally {
                if (i == intentos - 1) {
                    return null;
                }
            }
        }
        throw ultima;
    }

    public static void main(String[] args) throws Exception {
        Cuenta a = new Cuenta("A", 100_000);
        Cuenta b = new Cuenta("B", 0);
        transferir(a, b, 30_000);
        System.out.println("A=" + a.getSaldo() + " B=" + b.getSaldo());
    }
}
