package Skillbuilder;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.NumberFormat;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

public class StatsPt1 {

	private JFrame frame;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StatsPt1 window = new StatsPt1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public StatsPt1() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 592, 407);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);

		JLabel Title = new JLabel("Student Test Score");
		Title.setFont(new Font("Tahoma", Font.BOLD, 16));
		Title.setBounds(199, 11, 165, 42);
		panel.add(Title);

		JTextArea TextArea = new JTextArea();
		TextArea.setRows(15);
		TextArea.setColumns(40);
		TextArea.setEditable(false);
		TextArea.setBorder(new LineBorder(new Color(0, 0, 0)));
		TextArea.setBounds(77, 65, 432, 235);
		panel.add(TextArea);

		JButton Button = new JButton("Analyize Scores");
		Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TextArea.setText("");

				File dataFile = new File("C:\\Users\\38007008\\git\\CS30P2\\Chapter11\\src\\Skillbuilder\\TestStat");
				FileReader in;
				BufferedReader readFile;

				String stuName, score;
				double scoreValue;

				double lowScore = 100;
				double highScore = 0;
				double avgScore;
				double totalScore = 0;
				int numScores = 0;

				NumberFormat percent = NumberFormat.getPercentInstance();

				StringBuilder output = new StringBuilder();

				try {
					in = new FileReader(dataFile);
					readFile = new BufferedReader(in);

					output.append("Student Scored : \n");
					output.append("--------------------------- \n");

					while ((stuName = readFile.readLine()) != null) {
						score = readFile.readLine();
						numScores += 1;
						scoreValue = Double.parseDouble(score);

						output.append(stuName + " " + percent.format(scoreValue / 100) + "\n");
						totalScore += scoreValue;

						if (scoreValue < lowScore) {
							lowScore = scoreValue;
						}
						if (scoreValue > highScore) {
							highScore = scoreValue;
						}
					}

					avgScore = totalScore / numScores;

					output.append("\n STATISTICS: \n");
					output.append("--------------------------- \n");
					output.append("Low Score: " + percent.format(lowScore / 100) + "\n");
					output.append("High Score: " + percent.format(highScore / 100) + "\n");
					output.append("Average Score: " + percent.format(avgScore / 100) + "\n");
					output.append("Total Students: " + numScores + "\n");

					TextArea.setText(output.toString());

					readFile.close();
					in.close();

				} catch (FileNotFoundException ex) {
					System.out.println("File Could not be found.");
					System.err.println("FileNotFoundException: " + ex.getMessage());
				} catch (IOException ex) {
					System.out.println("Problem reading the file.");
					System.err.println("IOException: " + ex.getMessage());
				}
			}
		});

		Button.setFont(new Font("Tahoma", Font.BOLD, 13));
		Button.setBounds(199, 318, 165, 39);
		panel.add(Button);
	}
}