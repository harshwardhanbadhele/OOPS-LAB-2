import java.util.Scanner;
class credit
{



    int credit;
    credit(int id, int initial_balance, int charge, int dept)

    {
        System.out.println("The id of credit :"+id);
        System.out.println("The initial balance:"+initial_balance);
        System.out.println("The charge :"+charge);
        System.out.println("The dept :"+dept);
        this.credit = initial_balance + charge - dept;
    }
}
class A19L2P6
{
    static int limit;
    static
    {
        limit=5000;
        System.out.println("The limit of credit :"+limit);
    }


    public static void main(String []args)
    {
       // Scanner sc=new Scanner(System.in);
        credit C1=new credit(1,4500,1000,200);
        if(C1.credit>limit)
        {
            System.out.println("Credit available :"+(C1.credit-limit));
        }
        else
        {
            System.out.println("Credit unavailable ,limit exceded");

        }

    }
}