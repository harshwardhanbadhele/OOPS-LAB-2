import java.util.Scanner;


class calender
{
    int date;
    int month;
    int year;
    calender(int date,int month,int year)
    {
        this.date=date;
        this.month=month;
        this.year=year;

    }
    public void getCalender()
    {
        System.out.println(date+"/"+month+"/"+year);
    }
    void setCalender(int date,int month,int year)
    {
        this.date=date;
        this.month=month;
        this.year=year;
        System.out.println(date+"/"+month+"/"+year);
    }
}
class A19L2P4
{

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        calender c1=new calender(10,11,2026);
        c1.getCalender();
        System.out.println("Enter the new date :");
        int d=sc.nextInt();
        System.out.println("Enter the new month :");
        int m=sc.nextInt();
        System.out.println("Enter the new year :");
        int y=sc.nextInt();
        c1.setCalender(d,m,y);
        sc.close();

    }
}