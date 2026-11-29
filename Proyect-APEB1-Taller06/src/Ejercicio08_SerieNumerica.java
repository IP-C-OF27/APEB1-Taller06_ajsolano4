import java.util.Scanner;
/**
 * Ejercicio 08: "Generar e imprimir la siguiente serie y su sumatoria:
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)"
 * @author Antony Solano
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contCiclo = 1, numerador = 1, denominador = 1, signo = -1;
        double sumatoria = 0;
        String serie = "";
        do {
            sumatoria = sumatoria + signo * ((double) numerador / denominador);
            if (signo == -1) {
                serie = serie + "-(" + numerador + "/" + denominador + ")";
            } else {
                serie = serie + "+(" + numerador + "/" + denominador + ")";
            }
            signo = signo * -1;
            contCiclo++;
            denominador++;
        } while (contCiclo <= 10);
        System.out.println("Serie: " + serie);
        System.out.println("Sumatoria = " + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Serie: -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
Sumatoria = -0.6456349206349207
 * Pegue aquí la evidencia de la ejecución del .java
 */
