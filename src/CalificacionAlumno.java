public class CalificacionAlumno {
    // 1. Atributo tipo String para el nombre
    String nombre;
    // 2. Atributo tipo array para las 5 calificaciones
    int[] calificaciones = new int[5];

    // Método 1: Calcula y regresa el promedio
    public double calcularPromedio(int[] calificaciones) {
        double suma = 0;
        for (int i = 0; i < calificaciones.length; i++) {
            suma += calificaciones[i];
        }
        return suma / calificaciones.length;
    }

    // Método 2: Regresa la letra de la calificación final basada en el promedio
    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    // Método 3: Imprime los resultados (Recibe nombre, promedio y calificación letra)
    public void imprimirResultados(String nombre, double promedio, char calificacionLetra) {
        System.out.println("Nombre del estudiante: " + nombre);
        // Usamos this.calificaciones para acceder al atributo de la clase e imprimir el array
        System.out.println("Calificación 1: " + this.calificaciones[0]);
        System.out.println("Calificación 2: " + this.calificaciones[1]);
        System.out.println("Calificación 3: " + this.calificaciones[2]);
        System.out.println("Calificación 4: " + this.calificaciones[3]);
        System.out.println("Calificación 5: " + this.calificaciones[4]);
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacionLetra);
    }
}