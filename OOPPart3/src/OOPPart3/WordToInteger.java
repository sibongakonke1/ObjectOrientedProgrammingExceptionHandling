package OOPPart3;

public class WordToInteger {

	public static void main(String[] args) {
		String numbers="1,2,3,4";
		try {
		int values=Integer.parseInt(numbers);
		System.out.println(values);
		}
		
		catch(NumberFormatException e) {
			System.out.println("Invalid number");
		}
		
		finally {
			System.out.println("NumberFormatExecuton completed");
		}

	}

}
