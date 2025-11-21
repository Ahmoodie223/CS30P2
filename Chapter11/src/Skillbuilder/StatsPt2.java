package Skillbuilder;
import java.awt.EventQueue;
import java.io.*;
import java.text.NumberFormat;
import java.awt.BorderLayout;
import javax.swing.*;
import java.awt.Color;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.FocusEvent;
import java.awt.event.FocusAdapter;

public class StatsPt2
{
	private JFrame frame;
	private static final String FILE_PATH = "..\\Chapter11\\src\\Skillbuilders\\StuScores.dat";
	private File dataFile;
	StudentData inputDialog = new StudentData();

	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					StatsPt2 window = new StatsPt2();
					window.frame.setVisible(true);
				} 
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	public StatsPt2()
	{
		initialize();
	}

	private void initialize()
	{
		frame = new JFrame();
		frame.setBounds(100, 100, 568, 427);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 128, 128));
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);

		JLabel titlelbl = new JLabel("Student Test Scores");
		titlelbl.setFont(new Font("Tahoma", Font.BOLD, 11));
		titlelbl.setForeground(Color.WHITE);
		titlelbl.setHorizontalAlignment(SwingConstants.CENTER);
		titlelbl.setBounds(175, 20, 186, 23);
		panel.add(titlelbl);

		JTextArea txtEnterFileName = new JTextArea();
		txtEnterFileName.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e)
			{
				if (txtEnterFileName.getText().equals("Enter File Name to be created:"))
				{
					txtEnterFileName.setText("");
					txtEnterFileName.setForeground(Color.BLACK);
				}
			}
			public void focusLost(FocusEvent e)
			{
				if (txtEnterFileName.getText().isEmpty())
				{
					txtEnterFileName.setText("Enter File Name to be created:");
					txtEnterFileName.setForeground(Color.GRAY);
				}
			}
		});
		txtEnterFileName.setFont(new Font("Arial", Font.PLAIN, 13));
		txtEnterFileName.setText("Enter File Name to be created:");
		txtEnterFileName.setBorder(new LineBorder(new Color(0, 0, 0)));
		txtEnterFileName.setBackground(new Color(240, 240, 240));
		txtEnterFileName.setBounds(23, 54, 252, 22);
		txtEnterFileName.setForeground(Color.GRAY);
		panel.add(txtEnterFileName);

		JTextArea txtEnterNumberOf = new JTextArea();
		txtEnterNumberOf.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e)
			{
				if (txtEnterNumberOf.getText().equals("Enter number of student grades:"))
				{
					txtEnterNumberOf.setText("");
					txtEnterNumberOf.setForeground(Color.BLACK);
				}
			}
			public void focusLost(FocusEvent e)
			{
				if (txtEnterNumberOf.getText().isEmpty())
				{
					txtEnterNumberOf.setText("Enter number of student grades:");
					txtEnterNumberOf.setForeground(Color.GRAY);
				}
			}
		});
		txtEnterNumberOf.setText("Enter number of student grades:");
		txtEnterNumberOf.setFont(new Font("Arial", Font.PLAIN, 13));
		txtEnterNumberOf.setBorder(new LineBorder(new Color(0, 0, 0)));
		txtEnterNumberOf.setBackground(UIManager.getColor("Button.background"));
		txtEnterNumberOf.setBounds(23, 87, 252, 22);
		txtEnterNumberOf.setForeground(Color.GRAY);
		panel.add(txtEnterNumberOf);

		JTextArea resultArea = new JTextArea();
		resultArea.setFont(new Font("Arial", Font.PLAIN, 13));
		resultArea.setRows(15);
		resultArea.setColumns(40);
		resultArea.setEditable(false);
		resultArea.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultArea.setBackground(new Color(240, 240, 240));
		resultArea.setBounds(285, 54, 257, 272);
		panel.add(resultArea);

		JButton Datafilebutton = new JButton("Create Data File");
		Datafilebutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				String fileName = txtEnterFileName.getText().trim();
				String numGradeText = txtEnterNumberOf.getText().trim();

				if (fileName.isEmpty() || fileName.equals("EnterFileNametobecreated:") || numGradeText.isEmpty())
				{
					JOptionPane.showMessageDialog(null, "Please Enter both file name and number of students. ",
							"Input Error", JOptionPane.WARNING_MESSAGE);
				}

				try
				{
					int numStu = Integer.parseInt(numGradeText);

					StringBuilder studentData = new StringBuilder();

					for (int i = 0; i < numStu; i++)
					{
						int result = JOptionPane.showConfirmDialog(null, inputDialog,
								"Enter Data for Student " + (i + 1), JOptionPane.OK_CANCEL_OPTION);
						if (result != JOptionPane.OK_OPTION)
						{
							break;
						}

						String stuName = inputDialog.getStudentName().getText().trim();
						String stuGrade = inputDialog.getStudentGrade().getText().trim();

						if (stuName.isEmpty() || stuGrade.isEmpty())
						{
							JOptionPane.showMessageDialog(null, "Please Enter both name and Score",
									"Input Error", JOptionPane.WARNING_MESSAGE);

							i--;
							continue;
						}
						try
						{
							Double.parseDouble(stuGrade);
						}
						catch (NumberFormatException err)
						{
							JOptionPane.showMessageDialog(null, "Please Enter valid number for the score " + (i + 1),
									"Input Error", JOptionPane.WARNING_MESSAGE);

							i--;
							continue;
						}
						studentData.append(stuName).append("; ").append(stuGrade).append("\n");

						File dataFile = new File(fileName);
						FileWriter out = new FileWriter(dataFile);
						BufferedWriter writeFile = new BufferedWriter(out);

						writeFile.write(stuName);
						writeFile.newLine();
						writeFile.write(stuGrade);
						writeFile.newLine();

						writeFile.close();
						out.close();
					}

					resultArea.setText("Data Written to File:" + fileName + "\n");
					resultArea.append("STUDENTS ENTERED: \n");
					resultArea.append("-------------------------\n");
					resultArea.append(studentData.toString());
					resultArea.append("\nFile Created successfully");
				}
				catch (IOException err)
				{
					JOptionPane.showMessageDialog(null, "File could bnot be created" + err.getMessage(),
							"File Error", JOptionPane.ERROR_MESSAGE);
				}
				catch (NumberFormatException err)
				{
					JOptionPane.showMessageDialog(null, "Please Enter valid number for the students ",
							"Input Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		Datafilebutton.setBounds(80, 155, 128, 40);
		panel.add(Datafilebutton);

		JButton btnAnalyizeScores = new JButton("Analyze Scores");
		btnAnalyizeScores.setBounds(80, 205, 128, 40);
		panel.add(btnAnalyizeScores);
	}
}
