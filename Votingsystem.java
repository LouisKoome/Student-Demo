public class Votingsystem {
    public static void main(String[] args) {

        int age =19;
        boolean citizen =true;

        if (age>=18 && citizen)
        {
            int candidate = 2;

            switch (candidate)
                {
                    case 1:
                        System.out.println("Voted candidate 1");
                        break;

                    case 2:
                        System.out.println("Voted candidate 2");
                        break;
                        default:
                        System.out.println("Invalid candidate");
                }
        }
        else
        {
            System.out.println("Not Eligible");
        }
        
    }
}
