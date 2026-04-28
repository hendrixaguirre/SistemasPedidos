package org.pedidos.main2;

import org.pedidos.modelos2.Empleado;
import org.pedidos.modelos2.Empresa;

public class Main {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Luis", 500);

        emp.mostrarSalario();

        double bono = emp.calcularBono();
        System.out.println("Bono: " + bono);

        System.out.println("Salario total: " + emp.calcularSalarioTotal());

        emp.mostrarDescuento();
        Empleado emp2 = new Empleado("Jarold", 500);

        Empresa empresa = new Empresa(emp, emp2);
        System.out.println("Total salarios en la empresa: " + empresa.CalcularTotalSalarios());


    }
}
