class Bank{
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;
    Bank(String bankName,int userId,String userName,long accountNumber,String accountType,double balance){
        this.bankName=bankName;
        this.userId=userId;
        this.userName=userName;
        this.accountNumber=accountNumber;
        this.accountType=accountType;
        this.balance=balance;
    }
    void displayBankDetails(){
        System.out.println("Bank name: " + bankName);
    }
    void displayUserDetails(){
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }
    void displayAccountDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
    }
   String createAccountSummary(){
    String accountSummary = "Bank name: "+bankName +" \nUser name: "+userName+
    "\nAccount number: "+accountNumber+"\nAccount type: "+accountType+"\nBalance: "+balance;
    return accountSummary;
   }
  boolean hasMinimumBalance(double minimumBalance){
    boolean res = false;
    if(balance>=minimumBalance){
        return res=true;
    }
    else{
        return res;
    }
  }
  boolean deposit(double amount){
    if(amount>0){
        balance=balance+amount;
        return true;
    }
    else{
        return false;
    }
  }
  boolean withdraw(double amount){
    if(amount>0 && balance >= amount){
        balance=balance-amount;
        return true;
    }
    else{
        return false;
    }
  }
  double checkBalance(){
    return balance;
  }
  

}