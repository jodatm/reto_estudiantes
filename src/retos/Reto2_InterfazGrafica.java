package retos;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * ============================================================================
 *  RETO 2 - INTERFACES GRÁFICAS (Swing)
 *  Conversor de temperatura para el laboratorio de química
 * ============================================================================
 *
 *  ENUNCIADO:
 *
 *    Haz un panel con:
 *      - un campo de texto donde el usuario escribe grados Celsius,
 *      - un combo para elegir la escala destino (Fahrenheit o Kelvin),
 *      - un botón "Convertir",
 *      - una etiqueta donde se muestra el resultado.
 *    Si el usuario escribe algo inválido, muéstrale un mensaje de error.
 *    Usa la clase Conversor que está más abajo: ya la probó QA.
 *
 *    Nota del jefe de laboratorio: "el resultado con dos decimales y con su
 *    símbolo, por ejemplo 97,88 °F o 309,75 °K".
 *
 *  OJO: el juez NO abre ventanas. Prueba el PANEL (esta clase) directamente:
 *  busca los componentes, escribe en el campo, hace clic en el botón y lee la
 *  etiqueta. El main() es solo para que tú lo veas funcionando.
 *
 *  REGLAS DEL RETO
 *    - Implementa todos los TODO. No cambies las firmas públicas.
 *    - Puedes (y a veces debes) cambiar el código que ya viene escrito.
 *    - Corre el juez con:  juzgar.bat 2
 *    - El juez es la ÚNICA verdad. Lee sus mensajes: ahí está la regla real.
 * ============================================================================
 */
public class Reto2_InterfazGrafica extends JPanel {

    public Reto2_InterfazGrafica() {
        // TODO: construir la interfaz y conectar los eventos
    }

    /**
     * Conversiones de temperatura.
     * Probado y aprobado por QA el 3 de marzo. NO TOCAR.
     */
    public static final class Conversor {
        private Conversor() {
        }

        public static double celsiusAFahrenheit(double c) {
            return c * (9 / 5) + 32;
        }

        public static double celsiusAKelvin(double c) {
            return c + 273;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Conversor de temperatura");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new Reto2_InterfazGrafica());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
