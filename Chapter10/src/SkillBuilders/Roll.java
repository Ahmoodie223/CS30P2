package SkillBuilders;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class Roll {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Roll window = new Roll();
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
	public Roll() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 576, 478);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		
		
		JLabel Die6 = new JLabel("");
		Die6.setIcon(new ImageIcon(Roll.class.getResource("/SkillBuilders/Dice 6.jpg")));
		Die6.setBounds(370, 71, 74, 83);
		panel.add(Die6);

		JLabel Die1 = new JLabel("");
		Die1.setIcon(new ImageIcon(Roll.class.getResource("/SkillBuilders/Dice 1.jpg")));
		Die1.setBounds(99, 44, 74, 121);
		panel.add(Die1);
		
		JButton btnNewButton = new JButton("Click to roll!");
		btnNewButton.setBounds(128, 278, 316, 54);
		btnNewButton.setFont(new Font("Dubai", Font.BOLD, 40));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
						
					int newRoll;
					int newRoll6;
					newRoll = (int)(6 * Math.random() + 1);
					newRoll6 = (int)(6 * Math.random() + 1);
					String[] dieImages = {
							"../Chapter10/src/SkillBuilders/Dice 1.jpg",
							"../Chapter10/src/SkillBuilders/Dice 2.jpg",
							"../Chapter10/src/SkillBuilders/Dice 3.jpg",
							"../Chapter10/src/SkillBuilders/Dice 4.jpg",
							"../Chapter10/src/SkillBuilders/Dice 5.jpg",
							"../Chapter10/src/SkillBuilders/Dice 6.jpg"
					
					};
				
					Die1.setIcon(new ImageIcon(dieImages[newRoll - 1]));
				
					Die6.setIcon(new ImageIcon(dieImages[newRoll6- 1]));
				
			}

			
			
			
		});
		panel.setLayout(null);
		panel.add(btnNewButton);
		
		
	}
}
