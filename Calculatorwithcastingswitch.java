public class Calculatorwithcastingswitch {
    public static void main(String[] args) {

        double a =10.5;
        double b =5.2;
        int choice =2;

        switch (choice)
        {
            case 1:
                System.out.println("sum="+(a+b));
                break;
            case 2:
                System.out.println("Difference="+(a-b));
                break;
            case 3:
                System.out.println("Multiplication"+(a*b));
                break;
            case 4:
                System.out.println("Division"+(a/b));
                break;


        }
        

    }
}
