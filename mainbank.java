
import java.util.Scanner;

public class mainbank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		account ac=new account();
		while(true) {
			System.out.println("Bank");
			System.out.println("1.Create Account");
			System.out.println("2.Exit");
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
			if(choice==1) {
				System.out.println("Enter the bankname:");
				String bankname=sc.next();
				System.out.println("Enter the branchname:");
				String branchname=sc.next();
				System.out.println("Enter the accountholdername:");
				String accountholdername=sc.next();
				System.out.println("Enter the accountnumber:");
				int accountnumber=sc.nextInt();
				bank obj=new bank(bankname, branchname, accountholdername ,accountnumber);
				System.out.println("Account added successfull!");
				ac.checking(obj);
				
			}else if(choice==2) {
				System.out.println("Thank you!!!!");
			}else {
				System.out.println("Invalid choice");
			}
			
		}

	}

}
