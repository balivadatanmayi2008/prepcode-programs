class Student{
    String name="Mahi";
    void displaystudent(){
        System.out.println("Student Name");
    }
}
class Marks extends Student{
    void displaymarks(){
        System.out.println("Marks=98");
    }
}
class Result extends Marks{
    void displayresult(){
        System.out.println("Pass");
    }
}
public class Multi{
    public static void main(String[]arg){
        Result r = new Result();
        r.displaystudent();
        r.displaymarks();
        r.displayresult();
            }
}