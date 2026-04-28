/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.de.herencia;

public class DesarrolladorSenior extends Desarrollador {

    int aniosExperiencia;

    public DesarrolladorSenior(String nombre, int edad, double salario,
            String idEmpleado, String lenguaje, int aniosExperiencia) {
        super(nombre, edad, salario, idEmpleado, lenguaje);
        this.aniosExperiencia = aniosExperiencia;
    }

    public void darMentoria() {
        System.out.println(nombre + " esta mentoreando al equipo junior.");
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta liderando proyectos y escribiendo codigo en "
                + lenguaje + " con " + aniosExperiencia + " anios de experiencia.");
    }
}
