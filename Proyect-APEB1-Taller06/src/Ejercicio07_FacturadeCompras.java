import java.util.Scanner;
/**
 * Ejercicio 07: "Una empresa de comercialización de computadoras realiza el
 * proceso de venta haciendo un descuento por tipo de cliente: Si es cliente
 * tipo 1 hay un descuento del 10% Si es cliente tipo 2 hay un descuento del 20%
 * En caso que sea otro tipo de cliente, no hay descuento. Generar un proceso
 * que permita ingresar 7 ventas: por cada venta preguntar los siguiente datos:
 * Nombre del cliente Costo de la computadora (solo se vende una computadora por
 * transacción) Tipo de cliente Presentar el siguiente reporte: Cliente tipo 1,
 * compra computadora con precio $100"
 *
 * @author Antony Solano
 * @version 1.0
 */
public class Ejercicio07_FacturadeCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreClie, listado = "";
        int tipocliente;
        double costocompu, descuento, total;
        for (int contVentas = 1; contVentas <= 7; contVentas++) {
            System.out.println("Ingrese nombre del cliente: ");
            nombreClie = tcl.next();
            System.out.println("Costo de la computadora: ");
            costocompu = tcl.nextDouble();
            System.out.println("Ingrese tipo cliente: ");
            tipocliente = tcl.nextInt();
            if (tipocliente == 1) {
                descuento = costocompu * 0.10;
            } else if (tipocliente == 2) {
                descuento = costocompu * 0.20;
            } else {
                descuento = 0;
            }
            total = costocompu - descuento;
            listado = listado + "Cliente tipo " + tipocliente + ", compra computadora con precio $" + costocompu
                    + ", descuento $" + descuento + ", total a pagar $" + total + "\n";
        }
        System.out.println("Reporte de ventas");
        System.out.println(listado);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese nombre del cliente: 
Antony 
Costo de la computadora: 
100
Ingrese tipo cliente: 
1
Ingrese nombre del cliente: 
Anahi
Costo de la computadora: 
200
Ingrese tipo cliente: 
2
Ingrese nombre del cliente: 
Sanchez
Costo de la computadora: 
300
Ingrese tipo cliente: 
3
Ingrese nombre del cliente: 
Santiago
Costo de la computadora: 
400
Ingrese tipo cliente: 
1
Ingrese nombre del cliente: 
Pedro
Costo de la computadora: 
500
Ingrese tipo cliente: 
2
Ingrese nombre del cliente: 
Mau
Costo de la computadora: 
600
Ingrese tipo cliente: 
3
Ingrese nombre del cliente: 
John
Costo de la computadora: 
700
Ingrese tipo cliente: 
1
Reporte de ventas
Cliente tipo 1, compra computadora con precio $100.0, descuento $10.0, total a pagar $90.0
Cliente tipo 2, compra computadora con precio $200.0, descuento $40.0, total a pagar $160.0
Cliente tipo 3, compra computadora con precio $300.0, descuento $0.0, total a pagar $300.0
Cliente tipo 1, compra computadora con precio $400.0, descuento $40.0, total a pagar $360.0
Cliente tipo 2, compra computadora con precio $500.0, descuento $100.0, total a pagar $400.0
Cliente tipo 3, compra computadora con precio $600.0, descuento $0.0, total a pagar $600.0
Cliente tipo 1, compra computadora con precio $700.0, descuento $70.0, total a pagar $630.0
 * Pegue aquí la evidencia de la ejecución del .java
 */
