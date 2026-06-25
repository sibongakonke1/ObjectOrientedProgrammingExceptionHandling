package OOPPart3;

public class BankAccount1 {
	private String AccountHolder;
	private double balance;
	
	
	
	public BankAccount1(String AccountHolder, double balance ) {
		this.AccountHolder=AccountHolder;
		this.balance=balance;	
	}
	
	public String getAccountHolder(){
		return AccountHolder;
		
	}
	
	
	public double getBalance(){
		if(balance<0) {
			System.out.println("Balance cannot be less than 0 ");
			return balance;
		} else {
			return balance;
		}
		
	}
	
	
	public static void main(String[] args) {
		BankAccount1 details=new BankAccount1("Angel",-7000.00);
		System.out.println("Account holder: "+details.getAccountHolder());
		System.out.println("Balance "+details.getBalance());
	}
		
		
	}

