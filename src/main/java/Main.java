import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account a1 = new Account();
        Account a2 = new Account("504", "Yazeed Alhammami", 987378);
        Account a3 = new Account("5678", "Salem Alsarm", 99999);

        int amount = 0;
        int w = 0;

            while (true) {
                try {
                    System.out.println("Choose your operation ( 1.credit 2.debit 3.transfer 4.Account Inquiry ( -1 to exit )");
                    w = sc.nextInt();
                }catch (InputMismatchException e){
                    System.out.println("Invalid input! only Number 1-4.");
                    sc.nextLine();
                    continue;
                }


                if (w == -1) {
                    break;
                }



                if (w == 1 || w == 2 || w == 3) {
                    try {
                        System.out.print("Enter the amount: ");
                        amount = sc.nextInt();
                    }catch (InputMismatchException e){
                        System.out.println("Invalid input! positive Numbers only.");
                        sc.nextLine();
                        continue;
                    }
                }
                switch (w) {
                    case 1:
                        a3.credit(amount);
                        System.out.println(a3.toString());
                        break;
                    case 2:
                        a3.debit(amount);
                        System.out.println(a3.toString());
                        break;
                    case 3:
                        a3.transferTo(a2, amount);
                        System.out.println(a3.toString());
                        break;
                    case 4:
                        System.out.print(a3.toString());
                        break;
                    default:
                        System.out.println("Invalid input.");
                }
            }




        //__________________________________________________________________________________________________

        //____________________________________________________________________________________________________________

        Employee e1 = new Employee();
        Employee e2 = new Employee("1", "Yazeed", 65000);

        e1.setId("2");
        e1.setName("Ali");
        e1.setSalary(63000);


        System.out.println("    Employees\n__________\n"
                + e1.toString() + "\n_________\n" + e2.toString());

        System.out.println("\n__________________\n");
        System.out.println("The Annual Salary for emplyees: \n"
        + "Name: " + e1.getName() + "\nAnnual salary: " + e1.getAnnualSalary());

        System.out.println("\n__________________\n");
        System.out.println("The Annual Salary for emplyees: \n"
                + "Name: " + e2.getName() + "\nAnnual salary: " + e2.getAnnualSalary());


        System.out.println("\n__________________________\n");

        System.out.println("The salary for " + e1.getName() + " is " + e1.getSalary());
        System.out.println("The raise on salary by 10% is: " + e1.raisedSalary(10));

        System.out.println("\n__________________________\n");

        System.out.println("The salary for " + e2.getName() + " is " + e2.getSalary());
        System.out.println("The raise on salary by 20% is: " + e2.raisedSalary(20));

    } //main
    }//classmain


class Account {
    private String id;
   private String name;
   private int balance = 0;

    public Account() {

    }


    public Account(String id, String name, int balance){
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name) {
        if (name.length() > 2) {
            this.name = name;
        } else {
            System.out.println("Your name must be larger than 2 letters.");
        }
    }
    public int getBalance(){
        return balance;
    }
    private void setBalance(int balance){
        this.balance = balance;
    }

    public int credit(int amount) {
        if (amount <= 100000 && amount > 0) {
            this.balance += amount;
            System.out.println("An amount of " + amount + " has been credited to your account.");
        } else {
            System.out.println("Sorry you can't credit this amount.");
        }

        return this.balance;
    }
    public int debit(int amount){
        if (amount <= balance && amount > 0) {
            this.balance -= amount;
            System.out.println("An amount of " + amount + " has been debited from your account.");
            System.out.println("Take your money: " + amount);
        }else {
            System.out.println("Sorry, your balance is insufficient.");
        }
        return this.balance;
    }

    public int transferTo(Account another, int amount){
        if (amount > 0 && amount <= balance ) {
            this.balance -= amount;
            another.balance += amount;
            System.out.println("An amount of " + amount + " has been transferd to."
                    + "\nName: " + another.getName()
                    + "\nID: " + another.getId());
            System.out.println("\nLast Update for your account:");
        }else {
            System.out.println("Sorry, your balance is insufficient.");
        }
        return this.balance;
    }

    public String toString(){
        return  "Name: " + name + "\nID: " + id
                + "\nBalance: " + balance + "\n";
    }
}



class Employee{
    private String id;
    private String name;
    private int salary;


    public Employee(){

    }

    public Employee(String id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAnnualSalary(){
        return salary * 12;
    }
    public int raisedSalary(int precent){

         this.salary += (salary*precent) / 100;
         return salary;
    }
    public String toString(){
        return "Employee's name: " + name
                + "\nEmployee's ID: " + id
                +"\nEmployee's Salary: " + salary;
    }
}


