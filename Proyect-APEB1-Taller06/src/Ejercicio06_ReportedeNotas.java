import java.util.Scanner;
/**
 * Ejercicio 06: " Generar un programa Java que permita ingresar 4 estudiantes; 
 * por cada uno de ellos ingresar el nombre del estudiante, el promedio de 
 * ciclo. Presentar el siguiente reporte
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	         10	      Aprobado
Estudiante 2	         6.9	      Reprobado
Estudiante 3	          7	      Aprobado
Estudiante 4	          5	      Reprobado"
 * @author Antony Solano
 * @version 1.0
 */
public class Ejercicio06_ReportedeNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado, listado = "";
        double promedio;
        for (int contEstudiante = 1; contEstudiante <= 4; contEstudiante++) {
            System.out.println("Ingrese nombre del Estudiante: ");
            nombre = tcl.next();
            System.out.println("Ingrese el promedio del ciclo: ");
            promedio = tcl.nextDouble();
            if ( promedio < 7){
                estado = "Reprobado";
            } else {
                estado = "Aprobado";
            }
            listado = listado + nombre + "\t\t\t" + promedio + "\t\t" + estado + "\n";
        }
        System.out.println("Nombre del estudiante \t Promedio \t Estado");
        System.out.println(listado);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese nombre del Estudiante: 
Antony
Ingrese el promedio del ciclo: 
10
Ingrese nombre del Estudiante: 
Sanchez
Ingrese el promedio del ciclo: 
6,9
Ingrese nombre del Estudiante: 
Kenny
Ingrese el promedio del ciclo: 
7
Ingrese nombre del Estudiante: 
Pablo
Ingrese el promedio del ciclo: 
5
Nombre del estudiante 	 Promedio 	 Estado
Antony			10.0		Aprobado
Sanchez			6.9		Reprobado
Kenny			7.0		Aprobado
Pablo			5.0		Reprobado
 * Pegue aquí la evidencia de la ejecución del .java
 */