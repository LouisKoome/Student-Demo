class Laptop
{

    String brand ;
    int price ;

    void show()
    {
        System.out.println(brand + " costs " + price);
    }
}

public class Laptopdemo {
    public static void main(String[] args)
    {
        Laptop[] laptops = new Laptop [3];

        laptops [0] = new Laptop();
        laptops [1] = new Laptop();
        laptops [2] = new Laptop();

        laptops [0] . brand = "Dell";
        laptops [0] .price = 60000;

        laptops [1] .brand =" HP";
        laptops [1] .price = 85000;

        laptops [2] .brand = "Lenovo" ;
        laptops [2] .price = 65000;

        for ( int i=0; i < laptops.length ; i++)
        {
            laptops[i].show();
        }

        
    }
}
