package JavaBasics.JavaFundamentals_Yousuf.day1_basics;

public class SimpleInterest {

	public static void main(String[] args) {
		// Simple Interest= PTR/100
		float P=1000, T=6, R=2, TotAmt=0;
		float SI=(P*T*R)/100;
		
		TotAmt=SI+P;
		System.out.println("Simple Interest is "+ SI);
		System.out.println("Total Amount is "+ TotAmt);

	}

}
