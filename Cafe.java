/**
 * Cafe - Virtual Cafe POS program
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 5.0
 *
 */

package cafePackage;

//imports Scanner and Locale classes
import java.util.Locale;
import java.util.Scanner;

//imports NumberFormat class

import java.text.NumberFormat;

@SuppressWarnings("unused")
public class Cafe {
	
	// Reference index values for all menu items of item count arrays
	private static final int INDEX_BURGER = 0;
	
	private static final int INDEX_FRIES = 1;
	
	private static final int INDEX_WATER = 2;
	
	/**
	 * Prompts user for valid selection input for choice item
	 * 
	 * @param input - user input (Scanner object)
	 * @param itemName - reads arg for selected item
	 * @param inventory - holds counts for amount of each item left in storage
	 * @return selectionTotal - total amount of item ordered
	 */
	public static int getItemCount (Scanner input, String itemName, int[] inventory) {
			
		int selectionTotal = 0;
		int selection = 0;
		int selectItem = 0;
		
		// Logic for choosing which item has been selected
		if (itemName.equalsIgnoreCase("Cheeseburgers")) {
			
			selectItem = INDEX_BURGER;
			
		} else if (itemName.equalsIgnoreCase("French Fries")) {
			
			selectItem = INDEX_FRIES;
			
		} else if (itemName.equalsIgnoreCase("Waters")) {
			
			selectItem = INDEX_WATER;
		}
		
		/**
		 *  Runs selection logic to return amount of item ordered
		 *  Selection logic is the same for all items
		 */
		
		while (selection < 1) {
			
			//if selectedItem's inventory has been exhausted, item selection(s) are never procesed
			if (inventory[selectItem] > 0) {
				
				System.out.printf("%n%s" , "How many " + itemName + " would you like to order? ");	
				
				selection = input.nextInt();
			}
	
			// if inventory of item is zero displays zero statement
			if (inventory[selectItem] <= 0) {
				
				System.out.printf("%s%n" , "There are no more " + itemName + " in inventory, sorry.");
				selection = 1;
			
			// if selection is within limit of requested item in inventory 
			// verifies amount and returns to selectionTotal
			}  else if (selection <= inventory[selectItem]) {
					
				if (selection >= 1) {
					
					System.out.printf("%s%n" , "Adding " + selection + " to order.");
					
					inventory[selectItem] -= selection;
					
//						System.out.println(inventory[INDEX_BURGER]);
					
					selectionTotal += selection;
					
					
				} else if (selection < 1) {
					
					System.out.printf("%n%s%n" , "Number ordered cannot be less than 1");
					
				}
					
			// if amount of item requested is greater than available in inventory 
			// displays apology statement and returns remainder of item in inventory to selectionTotal
			} else {
				
				System.out.printf("%s%n" , "There is not enough in inventory to satisfy order.");
				
				System.out.printf("%s%n" , "Adding " + inventory[selectItem] + " to order.");
				
				selectionTotal += inventory[selectItem];

				inventory[selectItem] = 0;
				
			}
				
		} 
			
		
		return selectionTotal;
	}

	/**
	 *  Outputs receipt text
	 */
	public static void printReceiptSection() {

		System.out.printf("%n%s%n%s%n", "Receipt" , "-------");

	}
	
	/**
	 * Displays selected items to receipt
	 * 
	 * If discount applicable, applies discount markdown to receipt
	 * 
	 * @param count - choice item amount
	 * @param name - name of choice item
	 * @param cost - cost of choice item
	 * @param applyDiscount - checks if discount applicable
	 * @return discountValue - total amount reduced from select item if discount applicable
	 */
	public static double printReceiptSection(int count , String name , double cost, boolean applyDiscount) {
		
		double discountedValue = 0;
		
		for (int item = 1; item <= count; item++) {
			
			System.out.printf("%n%-5s %-16s $%.2f", 1 , name , cost);
	
			if (applyDiscount) {
				
				if (item % 10 == 0) {
				
					if (name.equalsIgnoreCase("Cheeseburger")) {
						
						System.out.printf("%n%-22s $(%.2f)", "10th Burger Free", cost);

						discountedValue += cost;
						
					} else {
					
					System.out.printf("%n%-22s $(%.2f)", "10th " + name + " Free", cost);
					
					discountedValue += cost;
					
					}	
				}		
			}	
		}
		
		return discountedValue;
	}
	
	/**
	 * Displays tax, total, subtotal, total items sold, and average cost to receipt
	 * 
	 * If applicable also displays VIP Discounted total and Gross Sales
	 * 
	 * @param grossSales - total value of sold items
	 * @param discount - total value of discounted items
	 * @param orders - how many of ordered amounts for each item
	 */
	public static void printReceiptSection(double grossSales, double discount, int[] orders) {
		
		double subtotal = grossSales;
		boolean discountTaken;
	
		int itemsSold = orders[INDEX_BURGER] + orders[INDEX_FRIES] + orders[INDEX_WATER];
		
		double tax = subtotal * 0.06;
		double total = subtotal + tax;

		double avgCost = 0;
		
		
		//checks if discount applicable
		if (grossSales >= 100) {
			
			discountTaken = true;
			
		} else {
			
			discountTaken = false;
		}
		
		if (itemsSold > 0) {
			
			avgCost = total / itemsSold;
		}
		
		//Gross Sales Format && VIP Discount Format

		if (discountTaken) {
				
			System.out.printf("%n%n%-22s $%.2f", "Gross Sales", grossSales);
			System.out.printf("%n%-22s $(%.2f) ", "\"VIP\" 5% Discount", discount);
				
		} else {
				
			System.out.println();
		} 
		
		if (discountTaken) {
			
			subtotal = subtotal - discount;
			
			tax = subtotal * 0.06;
			
			total = subtotal + tax;
			
			avgCost = total / itemsSold;
			
		}
		
		// Subtotal Format
		System.out.printf("%n%-22s $%.2f", "Subtotal", subtotal);
				
		// Tax Format
		System.out.printf("%n%-22s $%.2f",  "Tax", tax);

		// Total Format
		System.out.printf("%n%-22s $%.2f",  "Total", total);
		
		// Items Sold Format

		if (itemsSold == 1) {
			
			System.out.printf("%n%n%s Item Sold", itemsSold);
			
		} else {
			
			System.out.printf("%n%n%s Items Sold", itemsSold);
	
		}
		
		// Average Cost Format
		System.out.printf("%n$%.2f %s", avgCost, "Average Cost Per Item");

		
	}
	
	public static void printReceiptSection(int[] inventories) {
		
		System.out.printf("%n%n%s%n%s", "Inventory" , "----------");

		System.out.printf("%n%-23s%s", "Cheeseburger", inventories[INDEX_BURGER]);
		System.out.printf("%n%-23s%s", "French Fries", inventories[INDEX_FRIES]);
		System.out.printf("%n%-23s%s", "Water", inventories[INDEX_WATER]);

	}

	/**
	 * Reads users inputs and generates sales receipt
	 *
	 * @param args unused
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.printf("%s%n%n", "Copyright 2026 Howard Community College");
		
		//Initializes counter arrays
		// Max of 30 of each item available
		int[] inventories = {30, 30, 30};
		
		// Total amount ordered of each item
		int[] orders = new int[3];
		
		
		// Initializes menu item values
		
		final int MENU_CHEESEBURGER = 1;
				
		final int MENU_FRIES = 2;
				
		final int MENU_WATER = 3;
			
		final int MENU_CHECKOUT = 4;
				
		//Initializes Scanner object and counter variable
				
		Scanner user = new Scanner(System.in);
		int menuItem = 0;

		// Initializes menu items
		
		final double CHEESEBURGER_COST = 5.50;
		final double FRIES_COST = 3.25;
		
		// what kind of restaurant sells water for $2 jesus
		
		final double WATER_COST = 2.00;
		
		// vip discount and discount  taken variables
		
		double vipDiscount = 0;
		boolean discountTaken;
				
		//Welcome message
		System.out.println("Welcome to the Quad Cafe ordering system!");		
		
		
		
		
		/**
		 * 
		 *  A "while" loop with switch case control
		 *  
		 *  Prompts user with menu item selections
		 *  
		 *  Calculates total amount of items ordered
		 *  
		 *  If user input is "4" exits loop
		 *  
		 */
		
		
		while (menuItem != MENU_CHECKOUT) {
			
			//Prompts user for item selections
			System.out.printf("%n%s%n%s%n%s%n%s%n", "1. Add Cheeseburger" , "2. Add French Fries" , "3. Add Water" , "4. Checkout");
			System.out.print("\nPlease select a menu item (1-4): ");
			
			menuItem = user.nextInt();

			
			
			
			// case 1: if user input is 1 and selection total is greater than 0, cheeseburgers ordered increases
			// else if selection is less than one error message outputs
			switch (menuItem) {
			
			case MENU_CHEESEBURGER:
				
			orders[INDEX_BURGER] += getItemCount(user , "cheeseburgers", inventories);

			break;	
			// case 2: if user input is 2 and selection total is greater than 0, french fries oredred increases
			// else if selection is less than one error message outputs
			
			case MENU_FRIES:
					
				orders[INDEX_FRIES] += getItemCount(user , "french fries", inventories);
			
			break;
			// case 3: if user input is 3 and selection total is greater than 0, waters ordered increases
			// else if selection is less than one error message outputs
			case MENU_WATER:
					
				orders[INDEX_WATER] += getItemCount(user , "waters", inventories);

			
			break;	
			// case 4: if user input is 4, checkout statement
			case MENU_CHECKOUT:
							
				System.out.printf("%n%s%n" , "Proceeding to checkout. ");
				
			break;
			// default: Invalid selection statement if user input isn't within range (1-4)
			default:
				
			System.out.printf("%n%s%n", "Invalid menu selection. Please try again.");
				
			}
		}
			
			
		
		
		//input close
		user.close();
		
		/**
		 *  Checks if gross sales is greater than or equal to $100, if true VIP discount is applicable
		 *  
		 */
		
		final double GROSS_SALES = (CHEESEBURGER_COST * orders[INDEX_BURGER]) + 
				(FRIES_COST * orders[INDEX_FRIES]) + (WATER_COST * orders[INDEX_WATER]);
		
		if (GROSS_SALES >= 100) {
			
			discountTaken = true;
			
		} else {
			
			discountTaken = false;
		}
		
		/**
		 * Initializes order object
		 * 
		 * Calculates and formats all total and final item bills
		 * 
		 * Displays receipt
		 * 
		 */
		
//		NumberFormat order = NumberFormat.getCurrencyInstance(Locale.US);
//		
//		
//		final String cheeseburgerTotal = order.format((CHEESEBURGER_COST));
//		
//		final String friesTotal = order.format((FRIES_COST));
//		
//		final String waterTotal = order.format((WATER_COST));
		
//		final String subTotal = order.format(subtotal);
//		
//		final String billTax = order.format(tax);
//		
//		final String billTotal = order.format(total);
//		
//		final String grossTotal = order.format(GROSS_SALES);
//		
//		final String billAvgCost = order.format(avgCost);
		
		
				
		
		
		
		/**
		 *  If amount of any item is greater than or equal to one, item is printed on receipt
		 *  
		 *  If VIP discount was applicable, discounted items, total value of VIP discounted items, and gross sales are printed
		 *  
		 *  If VIP discount was not applicable, discounts and gross sales are never printed
		 */
	
		printReceiptSection();
		
		// Cheeseburger Format and applicable VIP discount additions
		
		vipDiscount += printReceiptSection(orders[INDEX_BURGER] , "Cheeseburger" , CHEESEBURGER_COST, discountTaken);	
		

		// Fries Format and applicable VIP discount additions
		
		vipDiscount += printReceiptSection(orders[INDEX_FRIES] , "Fry" , FRIES_COST , discountTaken);

		// Water Format and applicable VIP discount additions
		
		vipDiscount += printReceiptSection(orders[INDEX_WATER] , "Water" , WATER_COST , discountTaken);

		//Revenue Format
		
		printReceiptSection(GROSS_SALES, vipDiscount, orders);
		
		// Inventory Format
		
		printReceiptSection(inventories);
		


		
		
	}// end main

}// end Cafe class
