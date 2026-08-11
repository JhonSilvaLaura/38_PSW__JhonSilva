import org.junit.jupiter.api.Test;
import testing.silva.Calificaciones;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;


public class CalificacionesTest {

    private static final String LINEA = "============================================================";
    private int contadorTests = 0;

    @BeforeEach
    public void setup() {
        contadorTests++;
    }

    // ============================================
    // PRUEBAS PARA: calcularPromedio()
    // ============================================

    @Test
    public void testCalcularPromedioCaso1() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - calcularPromedio - CASO 1");
        System.out.println(LINEA);

        int[] valores = {15, 14, 16};
        int esperado = 15;

        System.out.println("Entrada: " + java.util.Arrays.toString(valores));
        System.out.println("Esperado: " + esperado);

        int resultado = Calificaciones.calcularPromedio(15, 14, 16);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(15, resultado, "El promedio de 15, 14, 16 debe ser 15");
    }

    @Test
    public void testCalcularPromedioCaso2() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - calcularPromedio - CASO 2");
        System.out.println(LINEA);

        int[] valores = {10, 12, 14};
        int esperado = 12;

        System.out.println("Entrada: " + java.util.Arrays.toString(valores));
        System.out.println("Esperado: " + esperado);

        int resultado = Calificaciones.calcularPromedio(10, 12, 14);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(12, resultado, "El promedio de 10, 12, 14 debe ser 12");
    }

    @Test
    public void testCalcularPromedioCaso3() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - calcularPromedio - CASO 3");
        System.out.println(LINEA);

        int[] valores = {20, 18, 16};
        int esperado = 18;

        System.out.println("Entrada: " + java.util.Arrays.toString(valores));
        System.out.println("Esperado: " + esperado);

        int resultado = Calificaciones.calcularPromedio(20, 18, 16);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));

        assertEquals(18, resultado, "El promedio de 20, 18, 16 debe ser 18");
    }

    // ============================================
    // PRUEBAS PARA: estaAprobado()
    // ============================================

    @Test
    public void testEstaAprobadoCaso1() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - CASO 4");
        System.out.println(LINEA);

        int promedio = 15;
        boolean esperado = true;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(15);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Descripcion: Promedio alto (15 >= 13)");

        assertTrue(resultado, "Un promedio de 15 debe estar aprobado");
    }

    @Test
    public void testEstaAprobadoCaso2() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - CASO 5 (LIMITE)");
        System.out.println(LINEA);

        int promedio = 13;
        boolean esperado = true;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(13);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Descripcion: Promedio en el limite minimo (13 >= 13)");

        assertTrue(resultado, "Un promedio de 13 (límite) debe estar aprobado");
    }

    @Test
    public void testEstaAprobadoCaso3() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - CASO 6");
        System.out.println(LINEA);

        int promedio = 12;
        boolean esperado = false;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(12);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Descripcion: Promedio bajo, debajo del limite (12 < 13)");

        assertFalse(resultado, "Un promedio de 12 no debe estar aprobado");
    }

    @Test
    public void testEstaAprobadoCaso4() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - CASO 7");
        System.out.println(LINEA);

        int promedio = 5;
        boolean esperado = false;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(5);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Descripcion: Promedio muy bajo (5 < 13)");

        assertFalse(resultado, "Un promedio de 5 no debe estar aprobado");
    }

    // ============================================
    // OCTAVO CASO DE PRUEBA (RETO)
    // ============================================

    @Test
    public void testEstaAprobadoCaso8_ValorNegativo() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - CASO 8 (RETO)");
        System.out.println(LINEA);

        int promedio = -5;
        boolean esperado = false;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(-5);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Descripcion: Valor negativo (edge case)");
        System.out.println("Justificacion:");
        System.out.println("   - Prueba robustez ante valores invalidos");
        System.out.println("   - Verifica comportamiento en casos extremos");
        System.out.println("   - Garantiza seguridad ante inputs no esperados");

        assertFalse(resultado, "Un promedio negativo (-5) no debe estar aprobado");
    }

    // ============================================
    // PRUEBAS ADICIONALES DE ROBUSTEZ
    // ============================================

    @Test
    public void testCalcularPromedioValorUnico() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - calcularPromedio - VALOR UNICO");
        System.out.println(LINEA);

        int[] valores = {15};
        int esperado = 15;

        System.out.println("Entrada: " + java.util.Arrays.toString(valores));
        System.out.println("Esperado: " + esperado);

        int resultado = Calificaciones.calcularPromedio(15);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Caso especial: Un unico valor");

        assertEquals(15, resultado, "El promedio de un único valor debe ser ese valor");
    }

    @Test
    public void testCalcularPromedioValoresCero() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - calcularPromedio - VALORES CERO");
        System.out.println(LINEA);

        int[] valores = {0, 0, 0};
        int esperado = 0;

        System.out.println("Entrada: " + java.util.Arrays.toString(valores));
        System.out.println("Esperado: " + esperado);

        int resultado = Calificaciones.calcularPromedio(0, 0, 0);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Caso especial: Todos los valores son cero");

        assertEquals(0, resultado, "El promedio de 0, 0, 0 debe ser 0");
    }

    @Test
    public void testEstaAprobadoValorCero() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - VALOR CERO");
        System.out.println(LINEA);

        int promedio = 0;
        boolean esperado = false;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(0);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Caso especial: Promedio cero");

        assertFalse(resultado, "Un promedio de 0 no debe estar aprobado");
    }

    @Test
    public void testEstaAprobadoValorAlto() {
        System.out.println("\n" + LINEA);
        System.out.println("TEST #" + contadorTests + " - estaAprobado - VALOR ALTO");
        System.out.println(LINEA);

        int promedio = 20;
        boolean esperado = true;

        System.out.println("Entrada (promedio): " + promedio);
        System.out.println("Esperado: " + esperado);

        boolean resultado = Calificaciones.estaAprobado(20);

        System.out.println("Resultado: " + resultado);
        System.out.println("Estado: " + (resultado == esperado ? "PASS" : "FAIL"));
        System.out.println("Caso especial: Promedio maximo");

        assertTrue(resultado, "Un promedio de 20 debe estar aprobado");
    }

}
