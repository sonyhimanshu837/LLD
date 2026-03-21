package AdderSubstractorWithSync;





import java.util.concurrent.Callable;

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
            count.incrementbyX(i);
            //lock.unlock();
        }
        return null;
    }
}
