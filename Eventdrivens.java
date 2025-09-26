import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Eventdrivens extends JFrame {

    
    private JTextField txtFirstName, txtLastName, txtMiddleName, txtMobile, txtEmail;
    private JButton btnSubmit, btnClearAll;
    private JFrame outputFrame;
    private JTextArea outputArea;

    public Eventdrivens() {
        setTitle("INPUT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(16, 16, 16, 16)); // padding
        mainPanel.setBackground(new Color(245, 247, 250));

        
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setOpaque(false);

        form.add(new JLabel("First Name:"));
        txtFirstName = new JTextField();
        form.add(txtFirstName);

        form.add(new JLabel("Last Name:"));
        txtLastName = new JTextField();
        form.add(txtLastName);

        form.add(new JLabel("Middle Name:"));
        txtMiddleName = new JTextField();
        form.add(txtMiddleName);

        form.add(new JLabel("Mobile Number:"));
        txtMobile = new JTextField();
        form.add(txtMobile);

        form.add(new JLabel("E-mail Address:"));
        txtEmail = new JTextField();
        form.add(txtEmail);

        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);

        btnSubmit = new JButton("Submit");
        btnClearAll = new JButton("Clear All");

        
        Dimension btnSize = new Dimension(110, 34);
        for (JButton b : new JButton[]{btnSubmit, btnClearAll}) {
            b.setPreferredSize(btnSize);
            b.setFocusPainted(false);
            b.setBackground(new Color(230, 232, 235));
            b.setOpaque(true);
            b.setBorder(new CompoundBorder(new LineBorder(new Color(170, 170, 170), 1, true),
                    new EmptyBorder(6, 12, 6, 12)));
        }

        btnPanel.add(btnSubmit);
        btnPanel.add(btnClearAll);

        mainPanel.add(form, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        
        btnSubmit.addActionListener(new btnSubmit());
        btnClearAll.addActionListener(new btnClearAll());

        pack();
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(420, 320));
        setVisible(true);
    }

   
    class btnSubmit implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            
            outputFrame = new JFrame("OUTPUT");
            outputFrame.setSize(400, 300);
            outputFrame.setLayout(new BorderLayout());
            outputFrame.setLocationRelativeTo(Eventdrivens.this);

            outputArea = new JTextArea();
            outputArea.setEditable(false);
            outputArea.setBorder(new EmptyBorder(12,12,12,12));
            outputArea.setFont(outputArea.getFont().deriveFont(14f));

           
            outputArea.setText(
                "First Name: " + txtFirstName.getText() + "\n" +
                "Last Name: " + txtLastName.getText() + "\n" +
                "Middle Name: " + txtMiddleName.getText() + "\n" +
                "Mobile Number: " + txtMobile.getText() + "\n" +
                "E-mail Address: " + txtEmail.getText()
            );

            outputFrame.add(new JScrollPane(outputArea), BorderLayout.CENTER);

            JButton btnOkay = new JButton("Okay");
            btnOkay.setPreferredSize(new Dimension(100, 32));
            btnOkay.setFocusPainted(false);
            btnOkay.setBorder(new CompoundBorder(new LineBorder(new Color(170,170,170),1,true), new EmptyBorder(6,12,6,12)));
            btnOkay.addActionListener(new btnOkay());
            JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER));
            p.add(btnOkay);
            outputFrame.add(p, BorderLayout.SOUTH);

            outputFrame.setVisible(true);

            
            btnSubmit.setEnabled(false);
        }
    }

    
    class btnClearAll implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            
            txtFirstName.setText("");
            txtLastName.setText("");
            txtMiddleName.setText("");
            txtMobile.setText("");
            txtEmail.setText("");

            
            btnSubmit.setEnabled(true);

            
            if (outputFrame != null) {
                outputFrame.dispose();
            }
        }
    }

    
    class btnOkay implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // Close output frame
            if (outputFrame != null) {
                outputFrame.dispose();
            }

            
            txtFirstName.setText("");
            txtLastName.setText("");
            txtMiddleName.setText("");
            txtMobile.setText("");
            txtEmail.setText("");

           
            btnSubmit.setEnabled(true);
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Eventdrivens::new);
    }
}
