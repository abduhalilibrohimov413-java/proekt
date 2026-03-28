package lesson1;

public class Main1 {
    public static void main(String[] args) {

      /*  Runnable runnable =()->{
            for (int i = 0; i <=10 ; i++) {
                System.out.println( Thread.currentThread().getName()+ " --> "+i );
            }
        };*/

//        new Thread(runnable).start();

       /* new Thread( ()->{
            for (int i = 0; i <=10 ; i++) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                }
                System.out.println( Thread.currentThread().getName()+ " --> "+i );
            }
        } ).start();*/


        Restoran restoran = new Restoran("osh");

        new Thread(() -> {

            String[] arr = {"osh, somsa, shorva"};
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
            for (String s : arr) {
                restoran.put(s);
            }
        }).start();

        new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
            for (int i = 0; i < 3; i++) {
                restoran.take();
            }
        }).start();

    }
}
