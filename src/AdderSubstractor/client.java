package AdderSubstractor;

import java.util.concurrent.*;

public class client  {
    static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex = Executors.newCachedThreadPool();
    Count c = new Count();
    Adder a = new Adder(c);
    Substractor s = new Substractor(c);
    Future<Void> res1 = ex.submit(a);
    Future<Void> res2 = ex.submit(s);
    res1.get();
    res2.get();
    System.out.println(c.value);

    }
    }

