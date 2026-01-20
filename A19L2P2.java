//program to give invoice of an hardware store purchasea
// part number(type string)
// a part description(type string)
// a quantity of the item being purchased(type int)
// a price per item(double)

import java.util.Scanner;
class invoice
{
    int number;
    String description;
    int quantity;
    int price;

    invoice(int number,String description,int quantity,int price)
    {
        this.number=number;
        this.description=description;
        this.quantity=quantity;
        this.price=price;
    }
    void getInvoice()
    {
        System.out.println("number :"+number);
        System.out.println("description :"+description);
        System.out.println("quantity :"+quantity);
        System.out.println("price :"+price);

    }
    void setInvoice(int number,String description,int quantity,int price)
    {
        this.number=number;
        this.description=description;
        if(quantity>0)
        {

            this.quantity=quantity;
        }
        else {
            System.out.println("invalid quantity");
            this.quantity=0;
        }
        if(price>0)
        {

            this.price=price;
        }
        else {
            System.out.println("invalid price");
            this.price=0;
        }
    }
    double getInvoiceAmount()
    {
        double amount=quantity*price;
        return amount;
    }

}
class A19L2P2
{
    public static void main(String[] args)
    {
        //Scanner sc=new Scanner(System.in);
        invoice A=new invoice(001,"screw driver",0,0);
        A.getInvoice();
        A.setInvoice(001,"screw driver",5,1500);
        A.getInvoice();
        double a=A.getInvoiceAmount();
        System.out.println("Invoice amount :"+a);

    }
}