import java.util.Scanner;
class A19L2P5
{
    Scanner sc=new Scanner(System.in);
   int avg_miles_per_gallons;
    A19L2P5()
   {
       System.out.println("enter the miles covered for the drive :");
       int miles=sc.nextInt();
       System.out.println("enter the gallons of fuel used for the drive :");
       int gallons=sc.nextInt();

       avg_miles_per_gallons=miles/gallons;
   }

    public static void main(String []args)
    {
        A19L2P5 d1=new A19L2P5();
        System.out.println("miles per gallons for drive 1 :"+d1.avg_miles_per_gallons);
        A19L2P5 d2=new A19L2P5();
        System.out.println("miles per gallons for drive 2 :"+d2.avg_miles_per_gallons);
        A19L2P5 d3=new A19L2P5();
        System.out.println("miles per gallons for drive 3 :"+d3.avg_miles_per_gallons);
        double result=((d1.avg_miles_per_gallons+ d2.avg_miles_per_gallons+ d3.avg_miles_per_gallons)/3);
        System.out.println("average miles per gallons for all drive  :"+result);
     //   sc.close();


    }
}