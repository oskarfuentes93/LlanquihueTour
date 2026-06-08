package app;

import model.Direccion;
import model.Empleado;

public class Main {

    public static void main(String[] args) {

        System.out.println("Ejecutando app.Main...\n");

        Direccion dir1 = new Direccion("Calle Los Pinos 123", "Llanquihue");
        Direccion dir2 = new Direccion("Av. Los Volcanes 456", "Puerto Montt");
        Direccion dir3 = new Direccion("Camino Los Lagos 789", "Frutillar");

        Empleado emp1 = new Empleado("Juan", "Perez", 35, "Guia", dir1);
        Empleado emp2 = new Empleado("Maria", "Gomez", 28, "Coordinadora", dir2);
        Empleado emp3 = new Empleado("Carlos", "Soto", 42, "Chofer", dir3);

        System.out.println(emp1);
        System.out.println();
        System.out.println(emp2);
        System.out.println();
        System.out.println(emp3);
    }
}