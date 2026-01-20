//program  to create a constructor to
import java.util.Scanner;
class A
{
    int toll;
    int fee;
    int miles;
    int gas;
    A(int toll,int fee,int miles,int gas)
    {
        super();
        this.gas=gas;
        this.fee=fee;
        this.toll=toll;
        this.miles=miles;

    }
    double getCost()
    {
        return (toll+fee+(gas*miles));
    }
}
class A19L2P1 {

    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the toll amount :");
        int toll=sc.nextInt();
        System.out.println("enter the parking fee amount :");
        int fee=sc.nextInt();
        System.out.println("enter the total miles :");
        int miles=sc.nextInt();
        System.out.println("enter the cost of gallons of gasoline :");
        int gas=sc.nextInt();
        A a=new A(toll,fee,miles,gas);
        System.out.println("Total cost :"+a.getCost());
        sc.close();

    }
}
