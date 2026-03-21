package Executor;

public class PrintNumber implements  Runnable{
    int number ;
    public  PrintNumber(int number){
        this.number = number;
    }
    @Override
    public void run() {
        System.out.println("Printing number on Thread:- "+ Thread.currentThread().getName()+ " with number " + number);
    }
}
