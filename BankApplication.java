import java.util.Scanner;
public class BankApplication {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
        String bankName = sc.nextLine();
        int userId = sc.nextInt();
        sc.nextLine();
        String userName = sc.nextLine();
        long accountNumber = sc.nextInt();
        sc.nextLine();
        String accountType = sc.nextLine();
        double openingBalance = sc.nextDouble();
        Bank obj = new Bank(bankName,userId,userName,accountNumber,accountType,openingBalance);
      
        String accountSummary = obj.createAccountSummary();
        double minimumBalance =sc.nextDouble();
        boolean res = obj.hasMinimumBalance(minimumBalance);
        if(res == true){
            System.out.println("Minimum balance is maintained.");
        }
        else{
            System.out.println("Minimum balance is not maintained.");
        }
        int choice=0;
        do { 
            choice = sc.nextInt();
            switch(choice){
                case 1: 
                    obj.displayBankDetails();
                    obj.displayUserDetails();
                    obj.displayAccountDetails();
                    break;
                case 2: 
                   double depositAmount = sc.nextDouble();
                   boolean res1 = obj.deposit(depositAmount);
                   if(res1==true){
                    System.out.println("succeeded");
                   }else{
                    System.out.println("failed");
                   }
                   break;
                case 3:
                   double withdrawAmount=sc.nextDouble();
                   boolean res2 = obj.withdraw(withdrawAmount);
                   if(res2==true){
                    System.out.println("succeeded");
                   }else{
                    System.out.println("failed");
                   }
                   break;
                case 4: 
                   double balance = obj.checkBalance();
                   System.out.println("Remaining balance: "+balance);
                   break;
                case 5: 
                   String summary=obj.createAccountSummary();
                   System.out.println(summary);
                   break;
                case 6: 
                   double minimumbalance = sc.nextInt();
                   boolean res3 = obj.hasMinimumBalance(minimumbalance);
                   if(res3==true){
                    System.out.println("minimum balance is maintained");
                   }else{
                    System.out.println("minimum balance is not maintained");
                   }
                   case 0:
                    System.out.println("Thankyou for using our bank.Have a greatday.");
            }
        } while(choice!=0);
        sc.close();        
    }
}
