import java.util.Scanner;
import java.util.Arrays;


public class SalesDashboard {
	
	public static void main(String [] args) {
		
		System.out.print("How many waiters will you enter?: ");
		
		Scanner in = new Scanner (System.in);
		
		int length = in.nextInt();
		
		in.nextLine(); //Buffer temizliği.
		
		Waiter[] waiterDatabase = new Waiter[length]; //Sınıf yardımı ile dizi oluşturuldu. 

        for (int i = 0; i < waiterDatabase.length; i++) { 
            System.out.println("\nRegistering Waiter #" + (i + 1));
            System.out.print("Name: ");
            String name = in.nextLine();
            
            waiterDatabase[i] = new Waiter(name);

            System.out.print("Enter sales for " + name + ": ");
            waiterDatabase[i].sales = in.nextDouble();
            in.nextLine(); // Buffer cleaning
        }

        System.out.println("\n - Registration Complete! -");
		
			
			
			//Garson ne kadar sattı
//
//		 indexno=  Arrays.binarySearch(waiterName,i);
//		   double exsales=waiterName[indexno].sales;	
//		   waiterName[i].sales=exsales +salesyeni;
		
//		
//		for (int i = 0; i < waiterName.length; i++) {
//            System.out.println("ID: " + i + " | Name: ");
//        }
//		
//		for (int i = 0; i < waiterName.length; i++) {
//		    double bonus = waiterName[i].calculateBonus();
//		    System.out.println("Waiter: " + waiterName[i].getWaiter() + 
//		                       " | Sale: " + waiterName[i].getSales() + 
//		                       " | Prim: " + bonus);
//		}
        
        String choice = "yes";
        while (choice.equalsIgnoreCase("yes")) {
            System.out.print("\nEnter the waiter's name to view stats: ");
            String searchName = in.nextLine();

            boolean found = false;
            for (int i = 0; i < waiterDatabase.length; i++) {
                if (waiterDatabase[i].getWaiter().equalsIgnoreCase(searchName)) {
                    double bonus = waiterDatabase[i].calculateBonus();
                    
                    System.out.println("\n[Record Found]");
                    System.out.println("ID     : " + i);
                    System.out.println("Waiter : " + waiterDatabase[i].getWaiter());
                    System.out.println("Sale   : " + waiterDatabase[i].getSales());
                    System.out.println("Bonus  : " + bonus);
                    
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Error: No record found for '" + searchName + "'.");
            }

            System.out.print("\nDo you want to search for another waiter? (yes/no): ");
            choice = in.nextLine();
        }
        

		
		
		in.close();
	}

}
