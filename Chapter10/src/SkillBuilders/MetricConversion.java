package SkillBuilders;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MetricConversion {

	private JFrame frame;
	private JTextField txtMetricConversion;
	private JTextField txtSelectWhatYou;
	private JTextField Output;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MetricConversion window = new MetricConversion();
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
	public MetricConversion() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 642, 406);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		txtMetricConversion = new JTextField();
		txtMetricConversion.setEditable(false);
		txtMetricConversion.setFont(new Font("Dubai", Font.BOLD, 40));
		txtMetricConversion.setText("Metric Conversion");
		txtMetricConversion.setBounds(148, 11, 331, 100);
		panel.add(txtMetricConversion);
		txtMetricConversion.setColumns(10);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Dubai", Font.PLAIN, 15));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Select a Conversion", "Feet to Meters", "Gallons to Liters", "Pounds to Kilograms", "Inches to Centimeters"}));
		comboBox.setBounds(181, 164, 258, 22);
		panel.add(comboBox);
		
		txtSelectWhatYou = new JTextField();
		txtSelectWhatYou.setEditable(false);
		txtSelectWhatYou.setFont(new Font("Dubai", Font.PLAIN, 15));
		txtSelectWhatYou.setText("Select what you would like to convert!");
		txtSelectWhatYou.setBounds(181, 122, 258, 22);
		panel.add(txtSelectWhatYou);
		txtSelectWhatYou.setColumns(10);
		
		JButton btnNewButton = new JButton("Click to Find Average");		
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setFont(new Font("Dubai", Font.BOLD, 15));
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
			
				if (comboBox.getSelectedItem().equals("Inches to Centimeters"))
				{
					Output.setText("1 inch = 2.54 centimeters");
				}
				else if (comboBox.getSelectedItem().equals("Feet to Meters"))
				{
					Output.setText("1 foot = 0.3048 meters");
				}
				else if (comboBox.getSelectedItem().equals("Gallons to Liters"))
				{
					Output.setText("1 gallon = 4.5461 liters");
				}
				else if (comboBox.getSelectedItem().equals("Pounds to Kilograms"))
				{
					Output.setText("1 pound = 0.4536 kilograms");
				}
				
	 
			 
					
				
			
			
			}
		});
		btnNewButton.setBounds(181, 208, 245, 40);
		panel.add(btnNewButton);
		
		Output = new JTextField();
		Output.setBackground(new Color(255, 255, 255));
		Output.setEditable(false);
		Output.setBounds(208, 272, 182, 47);
		panel.add(Output);
		Output.setColumns(10);
	}
}
