package Executor;

import java.util.concurrent.*;

public class client {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        //ExecutorService ex = Executors.newFixedThreadPool(10);
        ExecutorService ex = Executors.newCachedThreadPool();
        for (Integer i=1;i<=100; i++){
//            PrintNumber p = new PrintNumber(i);
            Multiplication m = new Multiplication(i);
            Future<Integer> e= ex.submit(m);
            Integer ans = e.get();
            System.out.println(ans);
        }
    }
}
