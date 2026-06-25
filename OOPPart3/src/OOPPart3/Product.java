package OOPPart3;

public class Product {
	private String productName;
	private double price;
	
	
	
	public void setProductName(String productName) {
		this.productName=productName;		
	}
	
	
	public String getProductName(){
		return productName;
	}
	
	
	public void setPrice(double price){
		if(price<=0) {
			System.out.println("Price must me grater than 0");
			} else {
		this.price=price;
		}	
	}
	
	public double getPrice(){
		return price;		
	}
	
	
	public static void main (String[] args) {
		Product details=new Product();
		details.setProductName("Blender");
		details.setPrice(-1000.00);
		System.out.println("Productct Name: "+details.getProductName());
		System.out.println("Price R "+details.getPrice());
	}

}
