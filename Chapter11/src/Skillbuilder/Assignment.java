package Skillbuilder;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class Assignment {

    private JFrame frame;
    private static final String FILE_PATH = "C:\\Users\\38007008\\git\\CS30P2\\Chapter11\\src\\Skillbuilder\\zzz.txt"; 
    private File textFile; 

    private JTextField Textfield1;
      
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Assignment window = new Assignment();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
           
    public Assignment() {
        initialize();
    }

    private void initialize() {
        textFile = new File(FILE_PATH);
        frame = new JFrame();	
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 434, 261);
        frame.getContentPane().add(panel);
        panel.setLayout(null);
        
        Textfield1 = new JTextField();
        Textfield1.setFont(new Font("Tahoma", Font.BOLD, 15));
        Textfield1.setEditable(false);
        Textfield1.setBounds(80, 35, 267, 48);
        panel.add(Textfield1);
        Textfield1.setColumns(10);
        
        JButton Button1 = new JButton("Keep File");
        Button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (textFile.exists()) {	
                    Textfield1.setText("The file already exists!");			
                } else {	
                    try {
                        if (textFile.createNewFile()) {
                            Textfield1.setText("The file has been created");
                        } else {	
                            Textfield1.setText("The file could not be created");
                        }
                    } catch (IOException ex) {
                        Textfield1.setText("Error: " + ex.getMessage());
                        System.err.println("IOException: " + ex.getMessage());
                    }
                }
            }
        });
        Button1.setFont(new Font("Tahoma", Font.BOLD, 13));
        Button1.setBounds(43, 154, 131, 60);
        panel.add(Button1);
        
        JButton Button2 = new JButton("Delete File");
        Button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (textFile.delete()) {
                    Textfield1.setText("The file has been deleted");
                } else {
                    Textfield1.setText("Failed to delete the file");
                }
            }
        });
        Button2.setFont(new Font("Tahoma", Font.BOLD, 13));
        Button2.setBounds(259, 157, 131, 54);
        panel.add(Button2);
    }
}
