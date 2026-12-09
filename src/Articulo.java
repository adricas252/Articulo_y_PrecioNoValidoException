public class Articulo {

    private final String nombre;
    private double precio;

    public Articulo(String nombre, double precioInicial) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artículo no puede ser nulo ni vacío.");
        }
        this.nombre = nombre.trim();
        actualizarPrecio(precioInicial);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo: " + nuevoPrecio);
        }
        this.precio = nuevoPrecio;
    }

    @Override
    public String toString() {
        return "Articulo{nombre='" + nombre + '\'' + ", precio=" + precio + '}';
    }
}
