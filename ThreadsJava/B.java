package ThreadsJava;

public class B extends Thread {
      public void run(){
        for(int i = 0 ; i <100 ; i++){
            System.out.println("Hello");
            try {
                Thread.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
