import java.util.Scanner;
/**
 * Ejercicio 04: "Realizar un programa Java que permita pedir por teclado el
 * nombre de 5 empleados. Por cada empleado se debe solicitar el nombre, numero
 * de días trabajados y costo del día trabajo. Calcular el valor a cancelar por
 * la empresa para cada empleado. Presentar un reporte como el siguiente: 
 * @author NombreAutor
 * @version 1.0
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);    
        String nombre;
        int DiasTrabaj;
        double costoDia, valorCancelar;
        String reporte = "NOMBRE\t\tNUMERO DE DIAS TRABAJADOS\tCOSTO DEL DIA\tCANTIDAD A CANCELAR\n";
        for (int i = 1; i <= 5; i++) {
            System.out.println("Ingrese el nombre del empleado: ");
            nombre = tcl.nextLine();
            System.out.println("Ingrese numero de dias trabajados: ");
            DiasTrabaj = tcl.nextInt();
            System.out.println("Ingrese costo del dia trabajo: ");
            costoDia = tcl.nextDouble();
            tcl.nextLine();
            valorCancelar = DiasTrabaj * costoDia;
            reporte += nombre + "\t\t" + DiasTrabaj + "\t\t\t\t$" + costoDia
                    + "\t\t$" + valorCancelar + "\n";
        }
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre del empleado: 
Antony
Ingrese numero de dias trabajados: 
10
Ingrese costo del dia trabajo: 
2,5
Ingrese el nombre del empleado: 
Luis
Ingrese numero de dias trabajados: 
11
Ingrese costo del dia trabajo: 
2
Ingrese el nombre del empleado: 
Pepe
Ingrese numero de dias trabajados: 
9
Ingrese costo del dia trabajo: 
3
Ingrese el nombre del empleado: 
Jostin
Ingrese numero de dias trabajados: 
5
Ingrese costo del dia trabajo: 
4
Ingrese el nombre del empleado: 
Fer
Ingrese numero de dias trabajados: 
12
Ingrese costo del dia trabajo: 
2
NOMBRE		NUMERO DE DIAS TRABAJADOS	COSTO DEL DIA	CANTIDAD A CANCELAR
Antony		10				$2.5		$25.0
Luis		11				$2.0		$22.0
Pepe		9				$3.0		$27.0
Jostin		5				$4.0		$20.0
Fer		12				$2.0		$24.0
 * Pegue aquí la evidencia de la ejecución del .java
 */
