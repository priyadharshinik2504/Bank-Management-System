
import java.util.Scanner;

public class bank {
	static Scanner sc=new Scanner(System.in);

	private String bankname;
	private String branchname;
	private static String accountholdername;
	private static int accountnumber;
	public  bank(String bankname,String branchname,String accountholdername,int accountnumber ) {
		this.bankname=bankname;
		this.branchname=branchname;
		this.accountholdername=accountholdername;
		this.accountnumber=accountnumber;
	}
	public String getBankname() {
		return bankname;
	}
	public void setBankname(String bankname) {
		this.bankname = bankname;
	}
	public String getBranchname() {
		return branchname;
	}
	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}
	public String getAccountname() {
		return accountholdername;
	}
	public void setAccountname(String accountname) {
		this.accountholdername = accountholdername;
	}
	public int getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}
	
	static int  balanceamount=10000;
	
	static void balance() {
		System.out.println("Account name"+accountholdername);
		System.out.println("Account number:"+accountnumber);
		System.out.println("Your bank balance is:"+balanceamount);
		 
		
	}
	static void deposit(){

    System.out.println("Enter the deposit amount:");
	int depositamount = sc.nextInt();
	System.out.println("You deposited a amount is:"+depositamount);	
	   balanceamount=balanceamount+depositamount;
	 System.out.println("your balance after deposit:"+balanceamount);
	}
	static void withdraw() {
		System.out.println("Enter the withdraw amount:");
		int withdrawalamount=sc.nextInt();
		System.out.println("You withdrawal amount is:"+withdrawalamount);
		
		
		if(withdrawalamount<=balanceamount) { 
			System.out.println("Withdrawal Successfully");
		    balanceamount=balanceamount-withdrawalamount;
		
		    System.out.println("the remaing balance after withdrawal:"+balanceamount);}
		
	      else {
				System.out.println("Insufficient balance");
		
	      }}
	

	
	
}
