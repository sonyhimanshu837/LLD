package AdderSubstractorWithSync;

public class Count {
    int   value =0 ;
    public  synchronized  void  incrementbyX(int x){
        value= value+x;
    }
    public  synchronized  void  decrementbyX(int x){
        value= value-x;
    }


}
