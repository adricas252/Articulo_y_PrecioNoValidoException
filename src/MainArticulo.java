public class MainArticulo {

    public static void main(String[] args) {
        Articulo articulo = new Articulo("Teclado mecánico", 49.99);
        System.out.println("Inicial: " + articulo);

        articulo.actualizarPrecio(59.50);
        System.out.println("Tras precio positivo (59.50): " + articulo);

        articulo.actualizarPrecio(0.0);
        System.out.println("Tras precio cero (0.0): " + articulo);

        try {
            articulo.actualizarPrecio(-15.0);
            System.out.println("Error: no debería haberse aceptado un precio negativo.");
        } catch (PrecioInvalidoException e) {
            System.out.println("PrecioInvalidoException capturada -> " + e.getMessage());
        }

        System.out.println("Estado final tras intento inválido: " + articulo);
    }
}
