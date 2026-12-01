
class person
{
    String name ;
    int age ;
      
    void introduce()
    {
        System.out.println("My name is " + name + "and i am " + age + "Years old. ");

    }
}

public class Stackdemo {
    public static void main(String[] args) {

        person p1 = new person ();
        p1.name = "ARNOLD";
        p1.age = 52 ;

        p1.introduce();

        
    }
}
