public class Lpractice5 {
    public static void main(String[] args) {
        int age =16;
        boolean hasID =true;
        if (age>=18 && hasID)
        {
            System.out.println("Allowed");
        }
        if(age<=18 || hasID)
        {
            System.out.println("Condition true");
        }
        if(!hasID)
        {
            System.out.println("No IDNo; ID");
        }
    }
}
