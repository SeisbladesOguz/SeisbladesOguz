
public class Waiter {
	
	private String name;
	double sales; // Satış miktarı burda.
	
	
	public Waiter (String name) {
		this.name = name;
		this.sales = 0;
	}
	
	public String getWaiter () {
		return this.name;
	}
	
	public double getSales() {
		return this.sales;
	}
	
	public double calculateBonus() {
	     //Satışın yüzde 10 prim olucak
	    return this.sales * 0.10;
	}

}
