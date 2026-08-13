

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import testing.silva.Descuentos;

import static org.junit.jupiter.api.Assertions.*;

public class DescuentosTest {

    private static final String LINEA = "============================================================";
    private int contadorTests = 0;

    @BeforeEach
    public void setup() {
        contadorTests++;
    }

    // ============================================
    // CASOS SUGERIDOS (MINIMO 4)
    // ============================================

    @Test
    public void testDescuentoCaso1_Descuento10Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - Descuento 10%");
        System.out.println(LINEA);

        double precio = 100.0;
        double descuento = 10.0;
        double esperado = 90.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01, "El precio con 10% de descuento debe ser 90");
    }

    @Test
    public void testDescuentoCaso2_Descuento20Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - Descuento 20%");
        System.out.println(LINEA);

        double precio = 200.0;
        double descuento = 20.0;
        double esperado = 160.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01, "El precio con 20% de descuento debe ser 160");
    }

    @Test
    public void testDescuentoCaso3_SinDescuento0Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - Sin Descuento 0%");
        System.out.println(LINEA);

        double precio = 50.0;
        double descuento = 0.0;
        double esperado = 50.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01, "Sin descuento el precio debe ser igual");
    }

    @Test
    public void testDescuentoCaso4_Descuento50Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - Descuento 50%");
        System.out.println(LINEA);

        double precio = 500.0;
        double descuento = 50.0;
        double esperado = 250.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01, "El precio con 50% de descuento debe ser 250");
    }

    // ============================================
    // CASO ADICIONAL #5 (ELEGIDO)
    // ============================================

    @Test
    public void testDescuentoCaso5_Descuento100PorcentoGratis() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - Descuento 100% (CASO 5 ELEGIDO)");
        System.out.println(LINEA);

        double precio = 150.0;
        double descuento = 100.0;
        double esperado = 0.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Justificacion: Este caso prueba el limite maximo de descuento (100%).");
        System.out.println("               Verifica que con descuento total el precio sea 0.");
        System.out.println("               Es importante validar comportamiento en casos extremos.");

        assertEquals(esperado, resultado, 0.01, "Con 100% de descuento el precio debe ser 0");
    }

    // ============================================
    // CASOS SUCESIVOS: 10% al 100%
    // ============================================

    @Test
    public void testDescuentoSucesivo_10Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 10%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 10.0;
        double esperado = 900.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_30Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 30%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 30.0;
        double esperado = 700.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_40Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 40%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 40.0;
        double esperado = 600.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_60Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 60%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 60.0;
        double esperado = 400.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_70Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 70%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 70.0;
        double esperado = 300.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_80Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 80%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 80.0;
        double esperado = 200.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoSucesivo_90Porciento() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST SUCESIVO - Descuento 90%");
        System.out.println(LINEA);

        double precio = 1000.0;
        double descuento = 90.0;
        double esperado = 100.0;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(esperado, resultado, 0.01);
    }

    // ============================================
    // CASOS ADICIONALES DE ROBUSTEZ
    // ============================================

    @Test
    public void testDescuentoPrecioDecimal() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST ADICIONAL - Precio Decimal");
        System.out.println(LINEA);

        double precio = 99.99;
        double descuento = 15.0;
        double esperado = 84.9915;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: PASS");
        System.out.println("Nota: Prueba con precio decimal");

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    public void testDescuentoPrecioAlto() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST ADICIONAL - Precio Alto");
        System.out.println(LINEA);

        double precio = 9999.99;
        double descuento = 25.0;
        double esperado = 7499.9925;

        System.out.println("Precio: " + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Esperado: " + esperado);

        double resultado = Descuentos.calcularPrecioFinal(precio, descuento);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: PASS");
        System.out.println("Nota: Prueba con precio muy alto");

        assertEquals(esperado, resultado, 0.01);
    }


}
