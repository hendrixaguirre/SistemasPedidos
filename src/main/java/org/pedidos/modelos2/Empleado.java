package org.pedidos.modelos2;

public class Empleado {
    String nombre;
    double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public void mostrarSalario(){
        System.out.println("Salario base: " + salarioBase);

    }

    public double calcularBono(){
        return salarioBase * 0.10;
    }

    public double calcularSalarioTotal(){
        return salarioBase + calcularBono();
    }

    public boolean aplicaDescuento(){
        return salarioBase > 400;
    }

    public void mostrarDescuento(){
        if (aplicaDescuento()){
            System.out.println("Se ha aplicado el descuento!");
        }else{
            System.out.println("No se ha aplicado el descuento!");
        }
    }
}
