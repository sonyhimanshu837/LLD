package Executor;

import javax.security.auth.callback.Callback;
import java.util.concurrent.Callable;

public class Multiplication implements Callable<Integer> {
    Integer number ;
    Multiplication(Integer number){
        this.number= number;

    }
    @Override
    public Integer call() throws Exception {
        //System.out.println("Printing number in thread:- "+ Thread.currentThread().getName() + " With value " + number*2);
       return  number*2;
    }
}
