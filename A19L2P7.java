import java.util.Scanner;
class A19L2P7 {
    double fee;
    public A19L2P7(String name,int time)
    {


        if(time<=3)
        {
            fee=2;
        }
        else if(time>=24){
            fee=10;
        }
        else
        {
            fee=3+(time-3)/2;
        }


    }
    public double getFee()
    {
        return fee;
    }
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name of driver :");
        String name=sc.nextLine();
        System.out.println("enter the duration of parking :");
        int time=sc.nextInt();
        A19L2P7 A=new A19L2P7(name,time);
        System.out.println("Total fees of parking :"+A.getFee());
        sc.close();
    }
}
