
class Student 
{
    String name ;
    int marks ;

    void display ()
    {
        System.out.println(name  +  "scored"  +  marks);

    }
}

public class Studentdemo {
    public static void main(String[] args) {

        Student s1 = new Student ();
        Student s2 = new Student ();

        s1 . name = "alice";
        s1 . marks = 80 ;

        s2 . name = "mark";
        s2 . marks = 50 ;

        s1. display ();
        s2. display();
        
    }
}
