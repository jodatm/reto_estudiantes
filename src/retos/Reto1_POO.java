package retos;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 *  RETO 1 - PROGRAMACIÓN ORIENTADA A OBJETOS
 *  Tienda "El Rebusque"
 * ============================================================================
 *
 *  ENUNCIADO (lo que el cliente mandó por WhatsApp):
 *
 *    Necesitamos modelar los productos de la tienda.
 *    - Todo producto tiene código, nombre y precio base.
 *    - Los precios se manejan en centavos (long) para no perder plata.
 *    - Los perecederos tienen descuento cuando están por vencer.
 *    - Los electrónicos pagan IVA.
 *    - Dos productos son iguales si tienen el mismo código.
 *    - Los productos se ordenan por precio.
 *    - El carrito guarda líneas (producto + cantidad) y calcula el total.
 *
 *    Nota del cliente: "el descuento de los perecederos es del 30%, eso no
 *    tiene ciencia, y el IVA es el normal".
 *
 *  REGLAS DEL RETO
 *    - Implementa todos los TODO. No cambies las firmas públicas: el juez las usa.
 *    - Puedes (y a veces debes) cambiar el código que ya viene escrito.
 *    - Corre el juez con:  juzgar.bat 1
 *    - El juez es la ÚNICA verdad. Si el enunciado y el juez no coinciden,
 *      gana el juez. Lee sus mensajes: ahí está la regla real.
 * ============================================================================
 */
public class Reto1_POO {

    // ------------------------------------------------------------------------
    // Producto
    // ------------------------------------------------------------------------
    public static abstract class Producto implements Comparable<Producto> {

        private final String codigo;
        private final String nombre;
        private final long precioBase; // en centavos

        public Producto(String codigo, String nombre, long precioBase) {
            // TODO: validar los datos
            this.codigo = codigo;
            this.nombre = nombre;
            this.precioBase = precioBase;
        }

        public String getCodigo() {
            return codigo;
        }

        public String getNombre() {
            return nombre;
        }

        public long getPrecioBase() {
            return precioBase;
        }

        /** Precio que paga el cliente por UNA unidad, en centavos. */
        public abstract long precioFinal();

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("TODO equals");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("TODO hashCode");
        }

        @Override
        public int compareTo(Producto otro) {
            throw new UnsupportedOperationException("TODO compareTo");
        }

        @Override
        public String toString() {
            return codigo + " - " + nombre;
        }
    }

    // ------------------------------------------------------------------------
    // Perecedero
    // ------------------------------------------------------------------------
    public static class Perecedero extends Producto {

        private final int diasParaVencer;

        public Perecedero(String codigo, String nombre, long precioBase, int diasParaVencer) {
            super(codigo, nombre, precioBase);
            this.diasParaVencer = diasParaVencer;
        }

        public int getDiasParaVencer() {
            return diasParaVencer;
        }

        @Override
        public long precioFinal() {
            throw new UnsupportedOperationException("TODO precioFinal de Perecedero");
        }
    }

    // ------------------------------------------------------------------------
    // Electronico
    // ------------------------------------------------------------------------
    public static class Electronico extends Producto {

        public Electronico(String codigo, String nombre, long precioBase) {
            super(codigo, nombre, precioBase);
        }

        @Override
        public long precioFinal() {
            throw new UnsupportedOperationException("TODO precioFinal de Electronico");
        }
    }

    // ------------------------------------------------------------------------
    // Carrito
    // ------------------------------------------------------------------------
    public static class Carrito {

        public static final class Linea {
            private final Producto producto;
            private final int cantidad;

            public Linea(Producto producto, int cantidad) {
                this.producto = producto;
                this.cantidad = cantidad;
            }

            public Producto getProducto() {
                return producto;
            }

            public int getCantidad() {
                return cantidad;
            }

            public long subtotal() {
                return producto.precioFinal() * cantidad;
            }
        }

        private final List<Linea> lineas = new ArrayList<>();

        public void agregar(Producto p, int cantidad) {
            throw new UnsupportedOperationException("TODO agregar");
        }

        public List<Linea> getLineas() {
            return lineas;
        }

        /** Total a pagar en centavos. */
        public long total() {
            throw new UnsupportedOperationException("TODO total");
        }
    }

    public static void main(String[] args) {
        Carrito c = new Carrito();
        c.agregar(new Perecedero("le-01", "Leche", 4_500_00, 2), 2);
        c.agregar(new Electronico("au-77", "Audifonos", 89_900_00), 1);
        System.out.println("Total: " + c.total() + " centavos");
    }
}
