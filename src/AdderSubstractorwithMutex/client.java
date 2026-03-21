package AdderSubstractorwithMutex;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class client {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex = Executors.newCachedThreadPool();
        Lock lock = new ReentrantLock();
    Count c = new Count();
    Adder a = new Adder(c, lock);
    Substractor s = new Substractor(c,lock);
    Future<Void> res1 = ex.submit(a);
    Future<Void> res2 = ex.submit(s);
    res1.get();
    res2.get();
    System.out.println(c.value);

    }
    }

