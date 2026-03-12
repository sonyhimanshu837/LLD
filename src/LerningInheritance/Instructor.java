package LerningInheritance;

public class Instructor extends  User{
    Instructor(){
        super("Himanshu", "Himanshu", "@qwwe");
    }

    @Override
    public  void run(){
    System.out.println("Inside Instructor");
    }

}
