package LerningInheritance;

public class client {
    public  static  void  main(String[] args){
        Instructor instructor=  new Instructor();
        instructor.email="sonyhimanshu@gmail.com";
        instructor.name="Himanshu";
        instructor.userName="Terabap";
        instructor.run();
        System.out.println("Printing Instructor "+instructor);
    }
}
