	import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import java.awt.List;

public class SalesDashboardGUI {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SalesDashboardGUI window = new SalesDashboardGUI();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	


	
	
	public SalesDashboardGUI() {
		initialize();
	}
	


	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		
		DefaultListModel<String> model = new DefaultListModel<>();
	    JList<String> list = new JList<>(model); 
		list.setBounds(64, 52, 339, 170); 
		frame.getContentPane().add(list); 
		
		JButton btnNewButton = new JButton("Start Regıstratıon");
		
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				
				String input = JOptionPane.showInputDialog("How many waiters will you enter?:");
				
				int length = Integer.parseInt(input);
				
				
				Waiter[] waiterDatabase = new Waiter[length]; 

				
				for (int i = 0; i < waiterDatabase.length; i++) {
		            
		            String name = JOptionPane.showInputDialog("Registering Waiter #" + (i + 1) + "\nName:");
		            
		        
		            waiterDatabase[i] = new Waiter(name);
		            
		            
		            
		           // model.addElement(waiterDatabase[i].getWaiter());
		            
		            

		            String salesStr = JOptionPane.showInputDialog("Enter sales for " + name + ":");
		            
		            waiterDatabase[i].sales = Double.parseDouble(salesStr);
//
//		            String name1 = waiterDatabase[i].getWaiter(); 
//		            double salesValue = waiterDatabase[i].getSales(); 
//		            double bonusValue = waiterDatabase[i].calculateBonus();
//				
//		            
//		            
//				
		            model.addElement("Name: " + waiterDatabase[i].getWaiter() + " | Sales: " + waiterDatabase[i].getSales() + " | Bonus: " +  waiterDatabase[i].calculateBonus());
		          
		          
		            
				
			}
				
			}
		});
		btnNewButton.setBounds(162, 10, 125, 21);
		frame.getContentPane().add(btnNewButton);
		
	
		
		
		

		
	}
	
	
}
