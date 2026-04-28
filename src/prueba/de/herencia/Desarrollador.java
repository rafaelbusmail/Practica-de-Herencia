/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.de.herencia;

public class Desarrollador extends Empleado {

    String lenguaje;

    public Desarrollador(String nombre, int edad, double salario, String idEmpleado, String lenguaje) {
        super(nombre, edad, salario, idEmpleado);
        this.lenguaje = lenguaje;
    }

    public void evaluarDesempeno() {
        System.out.println(nombre + " esta evaluando el desempeno del equipo.");
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta escribiendo codigo en " + lenguaje + ".");
    }
}
