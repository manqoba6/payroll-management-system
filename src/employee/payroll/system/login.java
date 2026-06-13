package employee.payroll.system;

import java.awt.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.swing.*;

public class login extends javax.swing.JFrame {

    public login() {
        initComponents();
        Toolkit toolkit = getToolkit();
        Dimension size = toolkit.getScreenSize();
        setLocation(size.width / 2 - getWidth() / 2, size.height / 2 - getHeight() / 2);
        currentDate();
    }

    public void currentDate() {
        Calendar cal = new GregorianCalendar();
        int month = cal.get(Calendar.MONTH);
        int year = cal.get(Calendar.YEAR);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        txt_date.setText((month + 1) + "/" + day + "/" + year);

        int second = cal.get(Calendar.SECOND);
        int minute = cal.get(Calendar.MINUTE);
        int hour = cal.get(Calendar.HOUR);

        lbl_time.setText(hour + ":" + (minute) + ":" + second);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel2 = new BackgroundPanel(); // Use custom BackgroundPanel
        cmd_Login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        txt_password = new javax.swing.JPasswordField();
        txt_combo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        txt_date = new javax.swing.JMenu();
        lbl_time = new javax.swing.JMenu();
        JLabel headingLabel = new JLabel("Emzini Wensizwa    Association"); // Heading label

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        jPanel2.setLayout(null);

        // Add heading label
        headingLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setBounds(10, 10, 300, 30); // Positioning the heading
        jPanel2.add(headingLabel);

        cmd_Login.setText("Login");
        cmd_Login.addActionListener(this::cmd_LoginActionPerformed);
        jPanel2.add(cmd_Login);
        cmd_Login.setBounds(160, 470, 70, 30);

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Username:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 360, 70, 14);

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Password:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(10, 400, 70, 14);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 11));
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Please enter your username and password");
        jPanel2.add(jLabel6);
        jLabel6.setBounds(10, 320, 241, 14);

        jPanel2.add(txt_username);
        txt_username.setBounds(100, 350, 132, 30);

        jPanel2.add(txt_password);
        txt_password.setBounds(100, 390, 132, 30);

        txt_combo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Admin", "Sales"}));
        jPanel2.add(txt_combo);
        txt_combo.setBounds(100, 430, 130, 30);

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Your Position:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(10, 440, 100, 14);

        jMenu2.setText("File");
        jMenuItem2.setText("Exit");
        jMenuItem2.addActionListener(e -> System.exit(0));
        jMenu2.add(jMenuItem2);
        jMenuBar1.add(jMenu2);

        jMenuBar1.add(jMenu3);

        txt_date.setText("Date");
        jMenuBar1.add(txt_date);

        lbl_time.setText("Time");
        jMenuBar1.add(lbl_time);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 788, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 509, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }

    private void cmd_LoginActionPerformed(java.awt.event.ActionEvent evt) {
        String username = txt_username.getText();
        String password = new String(txt_password.getPassword());
        String role = txt_combo.getSelectedItem().toString();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Username field is empty");
        } else if (password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Password field is empty");
        } else {
            if (role.equals("Admin")) {
                if (username.equals("admin") && password.equals("admin123")) {
                    JOptionPane.showMessageDialog(null, "Login Successful (Admin)");
                    openMainMenu();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Admin credentials");
                }
            } else if (role.equals("Sales")) {
                if (username.equals("sales") && password.equals("sales123")) {
                    JOptionPane.showMessageDialog(null, "Login Successful (Sales)");
                    openMainMenu();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Sales credentials");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid role selected");
            }
        }
    }

    private void openMainMenu() {
        // Replace this with actual redirection if you have a MainMenu class
        JOptionPane.showMessageDialog(null, "Welcome.");
        new MainMenu().setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new login().setVisible(true));
    }

    // Custom JPanel for background image
    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel() {
            // Load the background image
            backgroundImage = new ImageIcon(getClass().getResource("/employee/payroll/system/Images/bk3.jpg")).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Draw the background image
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    // Variables declaration
    private javax.swing.JButton cmd_Login;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel6;
    private javax.swing.JMenu jMenu2, jMenu3, txt_date, lbl_time;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JComboBox<String> txt_combo;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_username;
    // End of variables declaration
}
