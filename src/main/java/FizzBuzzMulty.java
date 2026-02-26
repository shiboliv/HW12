public class FizzBuzzMulty {

    private int current = 1;
    private int n;

    public FizzBuzzMulty(int n) {
        this.n = n;
    }

    public synchronized void fizz() {
        while (current <= n) {
            if (current % 3 == 0 && current % 5 != 0) {
                System.out.println("fizz");
                current++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public synchronized void buzz() {
        while (current <= n) {
            if (current % 5 == 0 && current % 3 != 0) {
                System.out.println("buzz");
                current++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public synchronized void fizzBuzz() {
        while (current <= n) {
            if (current % 5 == 0 && current % 3 == 0) {
                System.out.println("fizzbuzz");
                current++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public synchronized void number() {
        while (current <= n) {
            if (current % 3 != 0 && current % 5 != 0) {
                System.out.println(current);
                current++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void main(String[] args) {
        FizzBuzzMulty fb = new FizzBuzzMulty(25);
        Thread a = new Thread(fb::fizz);
        Thread b = new Thread(fb::buzz);
        Thread c = new Thread(fb::fizzBuzz);
        Thread d = new Thread(fb::number);

        a.start();
        b.start();
        c.start();
        d.start();
    }
}
