package Thread;

public class PrintHello implements  Runnable{
    @Override
    public void run() {
        System.out.println("Hello World on thread " + Thread.currentThread().getName());
    }
}
