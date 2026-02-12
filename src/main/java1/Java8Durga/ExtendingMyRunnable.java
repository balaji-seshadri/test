package main.java1.Java8Durga;

public class ExtendingMyRunnable extends MyRunnable{
    public static void main(String[] args) {
        Runnable r = () -> {
            for(int i=20;i<=40;i++){
                System.out.print(i+" ");
            }
        };
        r.run();
        //Thread t = new Thread(r);
        //t.start();
    }
}
