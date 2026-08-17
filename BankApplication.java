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
        obj.displayBankDetails();
        obj.displayUserDetails();
        obj.displayAccountDetails();
        String accountSummary = obj.createAccountSummary();
        double minimumBalance =sc.nextDouble();
        boolean res = obj.hasMinimumBalance(minimumBalance);
        if(res == true){
            System.out.println("Minimum balance is maintained.");
        }
        else{
            System.out.println("Minimum balance is not maintained.");
        }
        sc.close();
        



        
    }
}
