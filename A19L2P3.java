//program to get employee name and salary and print its yearly salary
class employee
{
    String fname;
    String lname;
    int salary;
    employee(String fname,String lname,int salary)
    {
        this.fname=fname;
        this.lname=lname;
        this.salary=salary;
    }
    void getEmployee()
    {
        System.out.println("First name :"+fname);
        System.out.println("last name :"+lname);
        System.out.println("Salary :"+salary);

    }
    void setEmployee(String fname,String lname,int salary)
    {

        this.fname=fname;
        this.lname=lname;
        if(salary>0)
        {

            this.salary=salary;
        }
        else
        {

            System.out.println("Invalid salary:");
        }

    }


}
class A19L2P3
{
    public static void main(String[] args)
    {
        employee A=new employee("rajendra","gyokers",15000);
        employee B=new employee("donarumma","shukla",-15000);
        B.getEmployee();
        A.getEmployee();
        A.setEmployee("rajendra","gyokers",15);
        B.setEmployee("rajendra","gyokers",-15);

    }
}