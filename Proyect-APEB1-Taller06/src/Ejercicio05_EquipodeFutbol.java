import java.util.Scanner;
/**
 * Ejercicio 05: "Equipo de futbol: Generar una solución que permita ingresar
 * jugadores de fútbol; por cada jugador se debe solicitar: Nombre el jugador
 * Posición en el campo de juego Edad Estatura"
 *
 * @author Antony Solano
 * @version 1.0
 */
public class Ejercicio05_EquipodeFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, apellido, posicion, listado = "";
        int edad, continuar, contJugadores = 0;
        double estatura, sumaedad = 0, sumaestatura = 0;
        do {
            System.out.println("Ingrese nombre del jugador: ");
            nombre = tcl.next();
            System.out.println("Ingrese apellido del jugador: ");
            apellido = tcl.next();
            System.out.println("Ingrese posicion del jugador: ");
            posicion = tcl.next();
            System.out.println("Ingrese la edad del jugador: ");
            edad = tcl.nextInt();
            System.out.println("Ingrese la estatura: ");
            estatura = tcl.nextDouble();
            contJugadores++;
            sumaedad = sumaedad + edad;
            sumaestatura = sumaestatura + estatura;
            listado = listado + contJugadores + ". " + nombre + " " + apellido + " -"
                    + posicion + "-, edad " + edad + ", estatura " + estatura + "\n";
            System.out.println("Quiere ingresar otro jugador? (1=si , 2=no): ");
            continuar = tcl.nextInt();
        } while (continuar == 1);
        System.out.println("Listado de Jugadores");
        System.out.print(listado);
        System.out.printf("Promedio de edades: %.1f%n", sumaedad / contJugadores);
        System.out.printf("Promedio de estaturas: %.1f%n ", sumaestatura / contJugadores);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese nombre del jugador: 
Antony 
Ingrese apellido del jugador: 
Solano 
Ingrese posicion del jugador: 
Arquero
Ingrese la edad del jugador: 
32
Ingrese la estatura: 
1,95
Quiere ingresar otro jugador? (1=si , 2=no): 
1
Ingrese nombre del jugador: 
Santiago 
Ingrese apellido del jugador: 
Sanhez
Ingrese posicion del jugador: 
Defensa
Ingrese la edad del jugador: 
24
Ingrese la estatura: 
1,85
Quiere ingresar otro jugador? (1=si , 2=no): 
1
Ingrese nombre del jugador: 
Moises
Ingrese apellido del jugador: 
Caicedo 
Ingrese posicion del jugador: 
Mediocentro
Ingrese la edad del jugador: 
19
Ingrese la estatura: 
1,88
Quiere ingresar otro jugador? (1=si , 2=no): 
1
Ingrese nombre del jugador: 
Angel 
Ingrese apellido del jugador: 
Mena
Ingrese posicion del jugador: 
Delantero 
Ingrese la edad del jugador: 
32
Ingrese la estatura: 
1,75
Quiere ingresar otro jugador? (1=si , 2=no): 
1
Ingrese nombre del jugador: 
Michael
Ingrese apellido del jugador: 
Estrada
Ingrese posicion del jugador: 
Delantero 
Ingrese la edad del jugador: 
27
Ingrese la estatura: 
1,93
Quiere ingresar otro jugador? (1=si , 2=no): 
2
Listado de Jugadores
1. Antony Solano -Arquero-, edad 32, estatura 1.95
2. Santiago Sanhez -Defensa-, edad 24, estatura 1.85
3. Moises Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Angel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades: 26.8
Promedio de estaturas: 1.87
 * Pegue aquí la evidencia de la ejecución del .java
 */
