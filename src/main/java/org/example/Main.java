package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {

        List<Producto> lvacia = new ArrayList<>();

        Producto p1 = new Producto("50", "zapatos", "50000");
        Producto p2 = new Producto("20","Camisa","40000");
        Pedidos pe1 = new Pedidos("5050", lvacia);

        pe1.agregar(p1);

        System.out.println(pe1.mostrarDetalles());


    }

    }
