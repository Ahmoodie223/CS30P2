import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Demo314 {

	private JFrame frame;
	private JTextField FN;
	private JTextField LN;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Demo314 window = new Demo314();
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
	public Demo314() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 544, 352);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		FN = new JTextField();
		FN.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) 
				{
				if (FN.getText().equals("First Name"))
				{
				FN.setText(null);	
				}
			}
			
				
			});
		FN.setForeground(new Color(128, 128, 128));
		FN.setFont(new Font("Tahoma", Font.PLAIN, 18));
		FN.setText("First Name");
		FN.setBounds(26, 11, 148, 62);
		panel.add(FN);
		FN.setColumns(10);
		
		LN = new JTextField();
		LN.addKeyListener(new KeyAdapter() {
			@Override		
			public void keyTyped(KeyEvent e) 
			{			
			if (LN.getText().equals("Last Name"))
			{	
				LN.setText(null);	
				}
			}
				
		}	
				
		
				
		
					
				
				
		
			
		);
		LN.setForeground(new Color(128, 128, 128));
		LN.setFont(new Font("Tahoma", Font.PLAIN, 18));
		LN.setText("Last Name");
		LN.setColumns(10);
		LN.setBounds(203, 11, 148, 62);
		panel.add(LN);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setForeground(new Color(128, 128, 128));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Select Grade", "10", "11", "12"}));
		comboBox.setBounds(36, 84, 110, 20);
		panel.add(comboBox);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Select School", "Crescent Heights", "Lester B. Pearson", "James Fowler", "Western"}));
		comboBox_1.setForeground(Color.GRAY);
		comboBox_1.setBounds(213, 84, 110, 20);
		panel.add(comboBox_1);
		
		JTextArea Disp = new JTextArea();
		Disp.setBackground(new Color(240, 240, 240));
		Disp.setBounds(26, 158, 297, 104);
		panel.add(Disp);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				
				
				
			
				
				String FirstName = FN.getText();
				String LastName = LN.getText();
				String grade;
				String school;
				
				if (comboBox.getSelectedItem().equals("12"))
				{
					grade = "12";
				}
				else if (comboBox.getSelectedItem().equals("11"))
				{
					grade = "11";
				}
				else
				{
					grade = "10";
				}


				if (comboBox_1.getSelectedItem().equals("Crescent Heights"))
				{
					school = "Crescent Heights";
				}
				else if (comboBox_1.getSelectedItem().equals("Lester B. Pearson"))
				{
					school = "Lester B. Pearson";
				}
				else if (comboBox_1.getSelectedItem().equals("James Fowler"))
				{
					school = "James Fowler";
				}
				else
				{
					school = "Western Canada";
				}


				Disp.setText(FirstName + " " + LastName + " is in grade " + grade
						+ "\nThey attend " + comboBox_1.getSelectedItem());
			}}
		);
		btnNewButton.setBounds(335, 174, 148, 46);
		panel.add(btnNewButton);
		
} }
	
