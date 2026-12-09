package Ejercicios2.Ejercicio1;

public class Cola {
    private boolean hayCli;
    private boolean disponible = false;


    public synchronized boolean get() {
        // Queda a la espera hasta que la cola se llene ("mientras cola vacía espero en wait()")
        while (!disponible) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        //Una vez hay valor disponible se devuelve
        disponible = false;
        notify();
        return hayCli;
    }


    public synchronized void put(boolean valor) {
        // Queda a la espera hasta que la cola se vacíe ("mientras haya datos en la cola espero en wait()")
        while (disponible){
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        hayCli = valor;
        disponible = true;
        notify();
    }



}
