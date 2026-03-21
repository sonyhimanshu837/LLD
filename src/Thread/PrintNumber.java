package Thread;

public class PrintNumber implements Runnable{
    private int number ;
    PrintNumber(int number){
        this.number= number ;
    }
    @Override
    public void run() {
        System.out.println("Printing number "+ number + "on thread "+ Thread.currentThread().getName()) ;
//        System.out.println("Kya bhau kaise ho mera thread h " + Thread.currentThread().getName());
    }
}
