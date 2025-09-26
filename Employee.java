class emp{
int employee_number;
String employee_name;
float employee_sal;

emp(){
    employee_number=456;
    employee_name="Bob";
    employee_sal=1000000f;
}
void displayDetails(){
    System.out.println(employee_number+" "+employee_name+" "+employee_sal);

}
}
class Employee{
    public static void main(String[] args) {
        emp employee1=new emp();
        employee1.displayDetails();
        emp employee2=new emp();
        employee2.displayDetails();
        emp employee3=new emp();
        employee3.displayDetails();

    }
}



