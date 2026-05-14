package com.eazybytes.financialmanagementsystem;

import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FinancialManagementSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(FinancialManagementSystemApplication.class, args);
		Scanner sc = new Scanner(System.in);
		Customer customer = new Customer(106, "Rajkumar", "9856898586");
		SavingsAccount savings = new SavingsAccount("SB1001", customer, (double)50000.0F);
		new CurrentAccount("C1452", customer, (double)500000.0F);
		FixedDepositAccount fd = new FixedDepositAccount("FD2001", customer, (double)200000.0F, 5);
		LoanService loanService = new LoanService();

		int option;
		do {
			System.out.println("\n FINANCE MANAGEMENT SYSTEM ");
			System.out.println("Enter your option :");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Show Balance");
			System.out.println("4. Savings Interest");
			System.out.println("5. FD Interest");
			System.out.println("6. EMI Calculator");
			System.out.println("7. UPI Payment");
			System.out.println("8. Card Payment");
			System.out.println("9. Exit");
			option = sc.nextInt();

			try {
				switch (option) {
					case 1:
						System.out.print("Enter Deposit Amount: ");
						double amountDeposit = sc.nextDouble();
						savings.deposit(amountDeposit);
						break;
					case 2:
						System.out.print("Enter Withdraw Amount: ");
						double withdraw = sc.nextDouble();
						savings.withdraw(withdraw);
						break;
					case 3:
						savings.showBalance();
						break;
					case 4:
						System.out.println("Savings Interest: " + savings.calculateInterest());
						break;
					case 5:
						System.out.println("FD Interest: " + fd.calculateInterest());
						break;
					case 6:
						double emi = loanService.calculateEMI((double)500000.0F, (double)9.5F, 60);
						System.out.println("Monthly EMI: " + emi);
						break;
					case 7:
						Thread upiThread = new PaymentThread(new UpiPayment(), (double)3000.0F);
						upiThread.start();
						break;
					case 8:
						Thread cardThread = new PaymentThread(new CardPayment(), (double)7000.0F);
						cardThread.start();
						break;
					case 9:
						System.out.println("Application Closed");
						break;
					default:
						System.out.println("Invalid Choice");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} while(option != 9);

		sc.close();
	}
}
