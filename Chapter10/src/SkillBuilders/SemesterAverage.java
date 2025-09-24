package SkillBuilders;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JLabel;

public class SemesterAverage {

	private JFrame frame;
	private JTextField txtSemesterAverages;
	private JTextField txtSemesterAverage;
	private JLabel lblNewLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SemesterAverage window = new SemesterAverage();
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
	public SemesterAverage() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 612, 460);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		JTextArea txtrEnterstGrade = new JTextArea();
		txtrEnterstGrade.addMouseListener(new MouseAdapter() {
			@Override
											
			public void mouseClicked(MouseEvent e) {
			
				if (txtrEnterstGrade.getText().equals("Enter 1st Grade:"))
				{
					txtrEnterstGrade.setText(null);
				}
			}
																						
		});
		txtrEnterstGrade.setForeground(new Color(0, 0, 0));
		txtrEnterstGrade.setFont(new Font("Monospaced", Font.BOLD, 13));
		txtrEnterstGrade.setBackground(new Color(255, 255, 255));
		txtrEnterstGrade.setText("Enter 1st Grade:");
		txtrEnterstGrade.setBounds(367, 63, 157, 51);
		panel.add(txtrEnterstGrade);
		
		JTextArea txtrEnterndGrade = new JTextArea();
		txtrEnterndGrade.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
			
				if (txtrEnterndGrade.getText().equals("Enter 2nd Grade:"))
				{
					txtrEnterndGrade.setText(null);
				}
			}
			
																				
			
		});
		txtrEnterndGrade.setText("Enter 2nd Grade:");
		txtrEnterndGrade.setForeground(new Color(0, 0, 0));
		txtrEnterndGrade.setFont(new Font("Monospaced", Font.BOLD, 13));
		txtrEnterndGrade.setBackground(Color.WHITE);
		txtrEnterndGrade.setBounds(367, 142, 157, 51);
		panel.add(txtrEnterndGrade);
		
		JTextArea txtrEnterrdGrade = new JTextArea();
		txtrEnterrdGrade.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				
				
				if (txtrEnterrdGrade.getText().equals("Enter 3rd Grade:"))
				{
					txtrEnterrdGrade.setText(null);
				}
			}								
			
		});
		txtrEnterrdGrade.setText("Enter 3rd Grade:");
		txtrEnterrdGrade.setForeground(new Color(0, 0, 0));
		txtrEnterrdGrade.setFont(new Font("Monospaced", Font.BOLD, 13));
		txtrEnterrdGrade.setBackground(Color.WHITE);
		txtrEnterrdGrade.setBounds(367, 234, 157, 51);
		panel.add(txtrEnterrdGrade);
		
		
		
		JButton btnNewButton = new JButton("Click to recieve Average!");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			int FirstGrade = Integer.parseInt( txtrEnterstGrade.getText());
			int SecondGrade = Integer.parseInt( txtrEnterndGrade.getText());
			int ThirdGrade = Integer.parseInt( txtrEnterrdGrade.getText());
			
			
			int average = (FirstGrade + SecondGrade + ThirdGrade) / 3;
			
			lblNewLabel.setText(" " + average);  
		
			
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(26, 234, 294, 51);
		panel.add(btnNewButton);
		
		txtSemesterAverage = new JTextField();
		txtSemesterAverage.setFont(new Font("Tahoma", Font.BOLD, 20));
		txtSemesterAverage.setText("Semester Average 2025-26");
		txtSemesterAverage.setBounds(22, 33, 308, 51);
		panel.add(txtSemesterAverage);
		txtSemesterAverage.setColumns(10);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(120, 326, 200, 30);
		panel.add(lblNewLabel);
	}
}