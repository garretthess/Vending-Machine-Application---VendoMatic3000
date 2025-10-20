package com.techelevator;

import java.io.IOException;
import java.util.Scanner;

public class Application {

	private final Scanner userInput = new Scanner(System.in);

	MachineInventory mi = new MachineInventory();

	BasicItem bi = new BasicItem();


	public static void main(String[] args) throws IOException{

		Application vm = new Application();
		vm.run();
	}

	public void run() throws IOException {
		System.out.println("Welcome to Vendo-matic 800");
		int result = 1;
		mi.createInventory();
		try {
			while (result != 0) {

				result = mainMenu();

			}
		} catch(IOException e) {
			System.out.println("An error occurred, please try again " + e.getMessage());
		}
	}

	public int mainMenu() throws IOException{
		System.out.println("");
		System.out.println("-------------------------");
		System.out.println("(1) Display vending machine items");
		System.out.println("(2) Purchase");
		System.out.println("(3) Exit");

		String menuChoice = userInput.nextLine();
		menuChoice = menuChoice.strip();
		int result = 1;

				if (menuChoice.equals("1")) {
					mi.printItemList();
					mainMenu();
				}else if (menuChoice.equals("2")) {
					purchaseMenu();
				}else if (menuChoice.equals("3")) {
					result = 0;
					System.out.println("Thank you for using the Vendo-Matic 800");
				}else if (menuChoice.equals("4")) {
					mi.writeToSalesReport();
				} else {
					System.out.println("Invalid input, please try again");
				}

			return result;
	}

	public void purchaseMenu() throws IOException{


		System.out.println("");
		System.out.println("-------------------------");
		System.out.print("Current Balance: $");
		System.out.println(String.format("%.2f", mi.getCurrentBalance()));
		System.out.println("(1) Feed Money");
		System.out.println("(2) Select Product");
		System.out.println("(3) Finish Transaction");

		String menuChoice = userInput.nextLine();
		menuChoice = menuChoice.strip();
		if (menuChoice.equals("1")) {
			Double moneyAdded = 1.0;
			mi.setCurrentBalance(mi.getCurrentBalance() + moneyAdded);
			String message = "FEED MONEY";
			mi.writeToLog(message, moneyAdded);
			purchaseMenu();
		}else if (menuChoice.equals("2")) {
			mi.printItemList();
			String selection = userInput.nextLine();
			String name = mi.getSelectionName(selection);
			itemSelection(selection, name);
			String type = mi.getSelectionType(name);
			if (type.equals("Chip")) {
				Chip item = new Chip();
				String message = item.getMessage();
				mi.dispense(name, message);
			} else if(type.equals("Drink")){
				Drink item = new Drink();
				String message = item.getMessage();
				mi.dispense(name, message);
			} else if (type.equals("Gum")){
				Gum item = new Gum();
				String message = item.getMessage();
				mi.dispense(name, message);
			} else if (type.equals("Candy")) {
				Candy item = new Candy();
				String message = item.getMessage();
				mi.dispense(name, message);
			}
			purchaseMenu();

		} else if (menuChoice.equals("3")) {
			mi.getChange(mi.getCurrentBalance());
			return;

		} else if(!menuChoice.equals("1") && !menuChoice.equals("2") && !menuChoice.equals("3")){
			System.out.println("Please try again");
			return;
		}
	}

	public void itemSelection(String selection, String name) throws IOException{

		if(!mi.isSelectionValid(selection)){
			System.out.println("Please select a valid item location");
			purchaseMenu();
		}
		if(!mi.isFundsEnough(name, mi.getCurrentBalance())){
			System.out.println("Insufficient Funds");
			purchaseMenu();
		}
		if(!mi.isItemInStock(name)){
			System.out.println("Item out of stock");
			purchaseMenu();
		}
	}
}
