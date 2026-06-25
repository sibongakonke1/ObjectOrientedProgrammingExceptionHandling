package OOPPart3;

public class BankAccount {
	private String accountHolder;
	private double balance;
	
	
	private void setAccountHolder(String accountHolder) {
		this.accountHolder=accountHolder;
	}
	
	public String getAccountHolder(){
		return accountHolder;
	}
	
	private void setBalance(double balance){
		if(balance<0){
			System.out.println("Balance cannot be less than 0");		
		}else {
		
		this.balance=balance;}
	}
	
	public double getBalance(){
			return balance;
	}
	
	public static void main (String[] args) {
		BankAccount details=new BankAccount();
		details.setAccountHolder("John");
		details.setBalance(-5.00);
		System.out.println("Account holder: "+details.getAccountHolder());
		System.out.println("Balance R"+details.getBalance());
		
	}

}
