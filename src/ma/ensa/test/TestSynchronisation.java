
package ma.ensa.test;

public class TestSynchronisation {

    public static void main(String[] args) {

        Compteur compteur = new Compteur();

        Thread t1 = new Thread(compteur);
        Thread t2 = new Thread(compteur);

        t1.start();
        t2.start();
    }
}

class Compteur implements Runnable {

    private int valeur = 0;

    public synchronized void incrementer() {

        valeur++;

        System.out.println(
                Thread.currentThread().getName()
                        + " : " + valeur
        );
    }

    @Override
    public void run() {

        for (int i = 0; i < 5; i++) {
            incrementer();
        }
    }
}
