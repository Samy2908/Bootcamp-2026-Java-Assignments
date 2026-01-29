package primitivedatatypes;

public class Double_Data_type {

	public static void main(String[] args) {
		double price = 19.99; // 'd' suffix is optional
		double taxRate = 0.07;
		double total = price + (price * taxRate);

		System.out.println("Price: " + price);
		System.out.println("Total with tax: " + total);

	}

}
