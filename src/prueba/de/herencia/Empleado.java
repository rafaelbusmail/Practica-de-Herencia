/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.de.herencia;

public class Empleado extends Persona {

    double salario;
    String idEmpleado;

    public Empleado(String nombre, int edad, double salario, String idEmpleado) {
        super(nombre, edad);
        this.salario = salario;
        this.idEmpleado = idEmpleado;
    }

    public void trabajar() {
        System.out.println(nombre + " esta trabajando.");
    }
}
