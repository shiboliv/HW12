public class Timer {
    private static Object monitor = new Object();
    public static volatile int time = 0;

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
           while (true) {
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               synchronized (monitor) {
                   time++;
                   if (time % 5 != 0) {
                       System.out.println("Past " + time + " seconds");
                   }
                   monitor.notifyAll();
               }
           }
        });

        Thread thread2 = new Thread(() -> {
           while (true) {
               synchronized (monitor) {
                   try {
                       monitor.wait();
                   } catch (InterruptedException e) {
                       throw new RuntimeException(e);
                   }
                   if (time % 5 == 0 && time != 0) {
                       System.out.println("PAST " + time + " SECONDS");
                   }
               }
           }
        });

        thread1.start();
        thread2.start();
    }
}
