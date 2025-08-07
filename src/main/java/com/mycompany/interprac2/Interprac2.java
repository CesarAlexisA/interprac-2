/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.interprac2;
import operaciones.operanum.operaResta;
import java.util.Scanner;
import operaciones.operanum.operaSuma;
import operaciones.operatext.operaconcatenar;

/**
 *
 * @author alexi
 */
public class Interprac2 {

    public static void main(String[] args) {
        String opc;
        int a=0,b=0;
        String c1="", c2="";
        Scanner teclado = new Scanner(System.in);
        System.out.println("QUE OPERACION DESEA REALIZAR\n\n");
        System.out.println("[1] Sumar 2 numeros");
        System.out.println("[2] Restar 2 numeros");
        System.out.println("[3] Concatenar 2 cadena");
        System.out.println("[4] RFC");
        System.out.println("[5] Salir");
        System.out.println("[]\n\n");
        System.out.println("Que operacion deseas: ");
        opc = teclado.next();
        switch (opc){
            case "1":
                System.out.println("Operacin de suma");
                System.out.println("Ingresa el primer numero");
                a=teclado.nextInt();
                System.out.println("Ingresa el segundo numero");
                b=teclado.nextInt();
                operaSuma operacion= new operaSuma(a, b);
                System.out.println("El resultado de la suma es "+ operacion.rsuma());
                break;
            case "2":
                System.out.println("Operacin de Resta");
                System.out.println("Ingresa el primer numero");
                a=teclado.nextInt();
                System.out.println("Ingresa el segundo numero");
                 b=teclado.nextInt();
                 operaResta operacionr= new operaResta(a, b);
                 System.out.println("El resultado de la resta es " + operacionr.rresta());
                break;
            case "3":
                System.out.println("Concatenacion de 2 cadenas");
                System.out.println("Ingresa la primera cadena");
                c1=teclado.next();
                System.out.println("Ingresa la segunda cadena");
                c2=teclado.next();
                operaconcatenar operac = new operaconcatenar(c1, c2);
                System.out.println("La concatenacion es: " + operac.rcadena());
                break;
            case "4": 
                System.out.println("Operación de RFC");

                System.out.print("Nombre: ");
                String nombre = teclado.next();

                System.out.print("Apellido paterno: ");
                String paterno = teclado.next();

                System.out.print("Apellido materno: ");
                String materno = teclado.next();

                System.out.print("Año de nacimiento (2 dígitos): ");
                String año = teclado.next();

                System.out.print("Mes de nacimiento (2 dígitos): ");
                String mes = teclado.next();

                System.out.print("Día de nacimiento (2 dígitos): ");
                String dia = teclado.next();

    // Generar un RFC muy básico (no oficial)
                String rfc = paterno.substring(0,1).toUpperCase() +
                 materno.substring(0,1).toUpperCase() +
                 nombre.substring(0,1).toUpperCase() +
                 año + mes + dia;

                System.out.println("RFC generado: " + rfc);
                break;
            case "5":
                System.out.println("Saliendo del programa...");
                System.exit(0);
                break;
         default:
                System.out.println("No existe la opcion");
                           }
    }
}

