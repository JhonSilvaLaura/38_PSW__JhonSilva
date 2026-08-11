package testing.silva;

public class Calificaciones {

    public static int calcularPromedio(int... calificaciones) {
        if (calificaciones.length == 0) {
            return 0;
        }

        int suma = 0;
        for (int cal : calificaciones) {
            suma += cal;
        }

        return suma / calificaciones.length;
    }

    public static boolean estaAprobado(int promedio) {
        return promedio >= 13;
    }


}
