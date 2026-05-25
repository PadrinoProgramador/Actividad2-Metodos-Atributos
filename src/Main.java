public class Main {
    public static void main(String[] args) {
        // Creamos el objeto alumno
        CalificacionAlumno alumno = new CalificacionAlumno();

        // Asignamos los valores de forma simple (Opción A)
        alumno.nombre = "Jorge Castañeda Cárdenas";
        alumno.calificaciones = new int[]{85, 90, 78, 92, 88};

        // Llamamos a los métodos y guardamos sus retornos
        double promedioCalculado = alumno.calcularPromedio(alumno.calificaciones);
        char letraFinal = alumno.obtenerCalificacionFinal(promedioCalculado);

        // Imprimimos el resultado final
        alumno.imprimirResultados(alumno.nombre, promedioCalculado, letraFinal);
    }
}