
package hospital.management.system;

        import javax.swing.*;
        import java.awt.*;
        import java.awt.event.ActionEvent;
        import java.awt.event.ActionListener;

public class NEW_EMPLOYEE extends JFrame implements ActionListener {

    JTextField textFieldName1, textemptype, textFieldphnum, textFieldsal,textFieldgmail,textFieldid;

    JButton b1 ,b2;
    NEW_EMPLOYEE(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Employee.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550,150,200,200);
        panel.add(label);

        JLabel labelName = new JLabel("NEW EMPLOYEE");
        labelName.setBounds(118,11,260,53);
        labelName.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(labelName);


        JLabel labelName1 = new JLabel("Name :");
        labelName1.setBounds(35,111,210,14);
        labelName1.setFont(new Font("Tahoma",Font.BOLD,14));
        labelName1.setForeground(Color.white);
        panel.add(labelName1);

        textFieldName1 = new JTextField();
        textFieldName1.setBounds(271,111,150,20);
        panel.add(textFieldName1);

        JLabel labelemptype = new JLabel("Employee Type");
        labelemptype.setBounds(35,151,210,14);
        labelemptype.setFont(new Font("Tahoma",Font.BOLD,14));
        labelemptype.setForeground(Color.white);
        panel.add(labelemptype);

        textemptype = new JTextField();
        textemptype.setBounds(271,151,150,20);
        panel.add(textemptype);


        JLabel labelphnum= new JLabel("Phone Number ");
        labelphnum.setBounds(35,191,210,14);
        labelphnum.setFont(new Font("Tahoma",Font.BOLD,14));
        labelphnum.setForeground(Color.white);
        panel.add(labelphnum);

        textFieldphnum = new JTextField();
        textFieldphnum.setBounds(271,191,150,20);
        panel.add(textFieldphnum);

        JLabel labelsal = new JLabel("Salary: ");
        labelsal.setBounds(35,231,200,17);
        labelsal.setFont(new Font("Tahoma",Font.BOLD,14));
        labelsal.setForeground(Color.white);
        panel.add(labelsal);

        textFieldsal = new JTextField();
        textFieldsal.setBounds(271,231,150,20);
        panel.add(textFieldsal);

        JLabel labelgmail = new JLabel("Gmail ");
        labelgmail.setBounds(35,271,210,17);
        labelgmail.setFont(new Font("Tahoma",Font.BOLD,14));
        labelgmail.setForeground(Color.white);
        panel.add(labelgmail);

        textFieldgmail = new JTextField();
        textFieldgmail.setBounds(271,271,150,20);
        panel.add(textFieldgmail);

        JLabel labelid = new JLabel("Id number");
        labelid.setBounds(35,311,210,17);
        labelid.setFont(new Font("Tahoma",Font.BOLD,14));
        labelid.setForeground(Color.white);
        panel.add(labelid);
        panel.add(labelid);

        textFieldid = new JTextField();
        textFieldid.setBounds(271,311,150,20);
        panel.add(textFieldid);


        b1 = new JButton("ADD");
        b1.setBounds(100,430,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.black);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(260,430,120,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.black);
        b2.addActionListener(this);
        panel.add(b2);

        setUndecorated(true);
        setSize(850,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1){
            conn c = new conn();


            String s1 =  textFieldName1.getText();
            String s2 =  textemptype.getText();
            String s3 =  textFieldphnum.getText();
            String s4 = textFieldsal.getText();
            String s5 = textFieldgmail.getText();
            String s6 = textFieldid.getText();

            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields.");
                return; // 🔴 Prevents continuing
            }

            // === Optional: Check for numeric salary ===
            try {
                Double.parseDouble(s4);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number for salary.");
                return;
            }

            // === Optional: Validate phone number length ===
            if (!s3.matches("\\d{11}")) { // for 11-digit phone number
                JOptionPane.showMessageDialog(null, "Phone number must be 11 digits.");
                return;
            }

            // === Optional: Basic email validation ===
            if (!s5.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid Gmail address.");
                return;
            }



            try {

                String q ="insert into EMP_INFO values ('"+s1+"', '"+s2+"','"+s3+"','"+s4+"', '"+s5+"', '"+s6+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "employee added Successfully");
                setVisible(false);

            }catch (Exception E) {
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }


    }

    public static void main(String[] args) {
        new NEW_EMPLOYEE();
    }


}
