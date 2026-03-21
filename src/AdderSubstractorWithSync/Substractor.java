package AdderSubstractorWithSync;




import java.util.concurrent.Callable;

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
            count.decrementbyX(i);

        }
        return null;
    }
}
