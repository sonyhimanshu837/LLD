package AdderSubstractor;

import java.util.concurrent.Callable;

public class Substractor implements Callable<Void> {
    private Count count;
    Substractor(Count count){
        this.count=count;

    }

    @Override
    public Void call() throws Exception {
        //System.out.println("Substracting");
        for(int i=1;i<=1000;i++){
            count.value= count.value-1;
        }
        return null;
    }
}
