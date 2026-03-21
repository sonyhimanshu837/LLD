package Thread;

public class main {
   public static void main(String[] args) {
       System.out.println("Mai chal rha hu thread p "+ Thread.currentThread().getName());

//     PrintNumber p = new PrintNumber(1);
//     Thread t1= new Thread(p);
//     t1.start();
       PrintHello h = new PrintHello();
       Thread t = new Thread(h);
       t.start();

     for(int i=1; i<=100;i++){
         PrintNumber p = new PrintNumber(i);
         Thread t1= new Thread(p);
         t1.start();
     }

    }
}
