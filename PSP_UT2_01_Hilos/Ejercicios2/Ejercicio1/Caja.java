package Ejercicios2.Ejercicio1;

import static java.lang.Thread.sleep;

public class Caja {
   // private Cola cola;
    private boolean estaDisponible;
    private int numCaja;

    public Caja(int numCaja) {
        this.numCaja = numCaja;
     //   this.cola = cola;
        estaDisponible = true;
    }

    public synchronized void procesarPago(int numCLi) {
        System.out.println("Caja " + numCaja + " atendiendo al cliente " + numCLi);

        try {
            sleep(5000);
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        } ;

        System.out.println("Caja " + numCaja + " terminó con el cliente " + numCLi);
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }
}
