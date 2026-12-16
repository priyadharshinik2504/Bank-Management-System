
import java.util.Scanner;

public class account {

public void checking(bank obj) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	     System.out.println("1.Account Balance");
	     System.out.println("2.Deposit Amount");
	     System.out.println("3.Withdraw Amount");
	     System.out.println("Enter your checking choice:");
	     int checking=sc.nextInt();
	     
	     int banks;
	     
	     if(checking==1) 
	    	 banks=1;
	     else if(checking==2)
	    	 banks=2;
	     else if(checking==3)
	    	 banks=3;
	    	 else
	    		 banks=4;
	    	  
	     
	     switch(banks) {
	     case 1:
	    	obj. balance();
	    	 break;
	    	 
	     case 2:
	    	obj. deposit();
	    	 break;
	    	 
	    	
	     case 3:
	    	 obj.withdraw();
	    	 break;
	     case 4:
	    	 System.out.println("Account saved.");
	    	 return;
	      
	     
	     }
	     
		


	}

}
