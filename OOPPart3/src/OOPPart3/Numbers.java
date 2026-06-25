package OOPPart3;

public class Numbers {
	
	public static void main (String[] args) {
		
		try {
			int[] myNumbers= {1,2,3,4,5};	
			System.out.println(myNumbers[0]);
		}
		
		catch(IndexOutOfBoundsException e){
			System.out.println("Index not available");
						
		}
		
		
	}

}
