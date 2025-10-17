import java.util.Random;

public class Filosofo extends Thread {

    private final Random random = new Random();
    private final int id;

    public Filosofo(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            final long tempoComendo = this.random.nextInt(5000, 10000);
            System.out.println("Filosofo " + this.id + " comendo por " + tempoComendo + " ms.");

            try {
                Thread.sleep(tempoComendo);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Filosofo " + this.id + " terminou de comer.");

            try {
                Thread.sleep(tempoComendo / 2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

}