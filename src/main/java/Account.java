//public class Account {
//    String id;
//    String name;
//    int balance = 0;
//
//    public Account() {
//
//    }
//
//
//    public Account(String id, String name, int balance){
//        this.id = id;
//        this.name = name;
//        this.balance = balance;
//    }
//
//    public String getId(){
//        return id;
//    }
//    public void setId(String id){
//        this.id = id;
//    }
//
//    public String getName(){
//        return name;
//    }
//    public void setName(String name) {
//        if (name.length() > 2) {
//            this.name = name;
//        } else {
//            System.out.println("Your name must be larger than 2 letters.");
//        }
//    }
//    public int getBalance(){
//        return balance;
//    }
//    private void setBalance(int balance){
//        this.balance = balance;
//    }
//
//    public int credit(int amount){
//       if (amount <= 100000 && amount > 0) {
//           System.out.println("An amount of " + amount + " has been added to your account.");
//       }else {
//           System.out.println("Sorry you can't credit this amount.");
//       }
//       return this.balance;
//
//    }
//
//    public int debit(int amount){
//        if (amount <= balance && amount > 0) {
//            this.balance -= amount;
//            System.out.println("Take your money: " + amount);
//        }else {
//            System.out.println("Sorry, your balance is insufficient.");
//        }
//        return this.balance;
//    }
//
//    public int transferTo(Account another, int amount){
//        if (amount > 0 && amount <= balance ) {
//            this.balance -= amount;
//            another.balance += amount;
//        }else {
//            System.out.println("Sorry, your balance is insufficient.");
//        }
//        return this.balance;
//    }
//
//    public String toString(){
//        return toString();
//    }
//}
