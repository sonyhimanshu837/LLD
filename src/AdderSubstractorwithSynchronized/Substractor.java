package AdderSubstractorwithSynchronized;



import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Substractor implements Callable<Void> {
    private Count count;
    //public Lock lock;
    Substractor(Count count){
        this.count=count;
        //this.lock=lock;
    }

    @Override
    public Void call() throws Exception {
        //System.out.println("Substracting");
        for(int i=1;i<=1000;i++){
            synchronized (count){
                count.value= count.value-1;
            }
        }
        return null;
    }
}
