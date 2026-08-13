package testing.silva;

public class Descuentos {

    public static double calcularPrecioFinal(double precio, double descuento) {
        return precio - (precio * descuento / 100);
    }

}
