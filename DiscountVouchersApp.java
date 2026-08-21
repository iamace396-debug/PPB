import java.util.Scanner;
import java.text.DecimalFormat;
public class DiscountVouchersApp {
	
	public static boolean isValidOrder(int numberOfOrders) {
		
		return(numberOfOrders >= 1 && numberOfOrders <=100);
		
	
	}
	
	public static double determineVoucherAmount(int numberOfOrders) {
		
		double voucherAmount =0;
		
		if(numberOfOrders >= 4 && numberOfOrders <= 6) {
			
			voucherAmount = numberOfOrders * 15.00;
			
			
		}
		else if(numberOfOrders >=7 && numberOfOrders <= 15) {
			
		 voucherAmount = numberOfOrders * 16.50;
			
			
			
		} 
		else if(numberOfOrders >=16 && numberOfOrders <= 30) {
			
		 voucherAmount = numberOfOrders * 18.00;
			
			
		} 
		else if(numberOfOrders >=31) {
			
		 voucherAmount = numberOfOrders * 20.00;
			
		
		} 
		
	
		return voucherAmount;
		
	}
	
	public static void displayVoucher(int numberOfOrders, String accountNumber, double voucherAmount) {
		
		DecimalFormat df = new DecimalFormat("R#.##");
		
		System.out.println("Account #: " + accountNumber);
		System.out.println("Number of orders: " + numberOfOrders);
		System.out.println("Vocher amount: " + df.format(voucherAmount));
		
		
	
		
	}
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		final int NUM_CLIENTS = 5;
		
		System.out.println("===== Discount Vouchers=======");
		
		for(int client = 1; client <= NUM_CLIENTS; client++) {
			
		System.out.print("Provide account number for client  " + client + ": ");
		String accountNumber = input.nextLine();
		
		System.out.print("Provide number of orders for client  " + client + ": ");
		int numberOfOrders = input.nextInt();
		input.nextLine();
		
		if(isValidOrder(numberOfOrders)) {
			
			double voucher = determineVoucherAmount(numberOfOrders);
			displayVoucher(numberOfOrders, accountNumber, voucher);
			
		}
		else {
			System.out.println("Invalid");
		}
			
		}
				
		
		
		
	}
	
}