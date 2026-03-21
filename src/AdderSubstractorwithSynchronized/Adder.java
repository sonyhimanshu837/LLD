package AdderSubstractorwithSynchronized;



import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Adder implements Callable<Void> {
    private Count count;
    //public Lock lock;
    Adder(Count count ){
        this.count=count;
       // this.lock=lock;
    }

    @Override
    public Void call() throws Exception {
        //System.out.println("Substracting");
        for(int i=1;i<=1000;i++){
            //lock.lock();
            synchronized (count){
                count.value= count.value+1;
            }

            //lock.unlock();
        }
        return null;
    }
}
