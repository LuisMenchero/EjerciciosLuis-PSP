package Ejercicios2.Ejercicio1;

import java.util.ArrayList;

public class CajasEjecucion {
    public static void main(String[] args) {
        Caja caja1 = new Caja(1);
        Caja caja2 = new Caja(2);
        Caja caja3 = new Caja(3);

        HiloCliente cli1 = new HiloCliente(1,caja1);
        HiloCliente cli2 = new HiloCliente(2,caja1);
        HiloCliente cli3 = new HiloCliente(3,caja1);
        HiloCliente cli4 = new HiloCliente(4,caja1);
        HiloCliente cli5 = new HiloCliente(5,caja1);
        HiloCliente cli6 = new HiloCliente(6,caja1);
        HiloCliente cli7 = new HiloCliente(7,caja1);
        HiloCliente cli8 = new HiloCliente(8,caja1);
        HiloCliente cli9 = new HiloCliente(9,caja1);
        HiloCliente cli10 = new HiloCliente(10,caja1);
        HiloCliente cli11 = new HiloCliente(11,caja1);
        HiloCliente cli12 = new HiloCliente(12,caja1);
        HiloCliente cli13 = new HiloCliente(13,caja1);
        HiloCliente cli14 = new HiloCliente(14,caja1);
        HiloCliente cli15 = new HiloCliente(15,caja1);

        Thread h1 = new Thread(cli1);
        Thread h2 = new Thread(cli2);
        Thread h3 = new Thread(cli3);
        Thread h4 = new Thread(cli4);
        Thread h5 = new Thread(cli5);
        Thread h6 = new Thread(cli6);
        Thread h7 = new Thread(cli7);
        Thread h8 = new Thread(cli8);
        Thread h9 = new Thread(cli9);
        Thread h10 = new Thread(cli10);
        Thread h11 = new Thread(cli11);
        Thread h12 = new Thread(cli12);
        Thread h13 = new Thread(cli13);
        Thread h14 = new Thread(cli14);
        Thread h15 = new Thread(cli15);

        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();
        h6.start();
        h7.start();
        h8.start();
        h9.start();
        h10.start();
        h11.start();
        h12.start();
        h13.start();
        h14.start();
        h15.start();

        System.out.println("Supermercado cerrado");
    }
}
