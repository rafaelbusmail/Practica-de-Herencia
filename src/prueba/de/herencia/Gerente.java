/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.de.herencia;

public class Gerente extends Empleado {

    String departamento;

    public Gerente(String nombre, int edad, double salario, String idEmpleado, String departamento) {
        super(nombre, edad, salario, idEmpleado);
        this.departamento = departamento;
    }

    public void darCapacitacion() {
        System.out.println(nombre + " esta dando una capacitacion al departamento de " + departamento + ".");
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta coordinando el departamento de " + departamento + ".");
    }
}
