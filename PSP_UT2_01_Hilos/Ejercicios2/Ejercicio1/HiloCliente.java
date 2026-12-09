package Ejercicios2.Ejercicio1;

public class HiloCliente implements Runnable{
    private int numCli;
    private boolean haSidoAtendido;
    private Caja c;

    public HiloCliente(int numCli, Caja c) {
        this.numCli = numCli;
        this.c = c;
        haSidoAtendido = false;
    }

    public void run() {

        do {
            if (c.isEstaDisponible()) {
                c.procesarPago(numCli);
            } else {
                try {
                    wait();
                } catch (Exception e) {}
            }
        } while (haSidoAtendido);


    }
}
