/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.de.herencia;

import java.util.Scanner;

public class TechCorp {

    static Empleado[] empleados = new Empleado[10];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        empleados[0] = new Desarrollador("Ana Lopez", 28, 45000, "EMP-001", "Java");
        empleados[1] = new Gerente("Carlos Reyes", 42, 80000, "EMP-002", "Tecnologia");
        empleados[2] = new DesarrolladorSenior("Maria Torres", 35, 70000, "EMP-003", "Python", 10);
        total = 3;

        int opcion;
        do {
            System.out.println("\n===== TECHCORP =====");
            System.out.println("1. Hacer trabajar a todos");
            System.out.println("2. Ver salarios");
            System.out.println("3. Habilidades especificas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1: hacerTrabajar();     break;
                case 2: verSalarios();       break;
                case 3: habilidadesUnicas(); break;
                case 0: System.out.println("Cerrando sistema."); break;
                default: System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    static void hacerTrabajar() {
        System.out.println("\n--- TRABAJANDO ---");
        for (int i = 0; i < total; i++) {
            empleados[i].trabajar();
        }
    }

    static void verSalarios() {
        System.out.println("\n--- SALARIOS ---");
        for (int i = 0; i < total; i++) {
            System.out.println(empleados[i].nombre
                    + " (" + empleados[i].getClass().getSimpleName() + ")"
                    + " -> L. " + empleados[i].salario);
        }
    }

    static void habilidadesUnicas() {
        System.out.println("\n--- HABILIDADES ESPECIFICAS ---");
        for (int i = 0; i < total; i++) {
            if (empleados[i] instanceof DesarrolladorSenior) {
                DesarrolladorSenior s = (DesarrolladorSenior) empleados[i];
                s.darMentoria();
                s.evaluarDesempeno();
            } else if (empleados[i] instanceof Desarrollador) {
                Desarrollador d = (Desarrollador) empleados[i];
                d.evaluarDesempeno();
            } else if (empleados[i] instanceof Gerente) {
                Gerente g = (Gerente) empleados[i];
                g.darCapacitacion();
            }
        }
    }
}