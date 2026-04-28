package org.pedidos.modelos2;

public class Empresa {
    Empleado empleado;
    Empleado empleado2;

    public Empresa(Empleado empleado, Empleado empleado2) {
        this.empleado = empleado;
        this.empleado2 = empleado2;
    }

    public double CalcularTotalSalarios(){
        return empleado.calcularSalarioTotal() + empleado2.calcularSalarioTotal();
    }
}
