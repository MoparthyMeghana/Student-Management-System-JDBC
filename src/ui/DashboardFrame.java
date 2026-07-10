package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import dao.UserDAO;
import model.User;

public class DashboardFrame extends JFrame {

    private User user;

    private JLabel lblWelcome;
    private JLabel lblId;
    private JLabel lblName;
    private JLabel lblStudentId;
    private JLabel lblEmail;
    private JLabel lblPhone;

    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnLogout;

    public DashboardFrame(User user) {

        this.user = user;

        // Frame Properties
        setTitle("Dashboard");
        setSize(500, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Components
        lblWelcome = new JLabel("Welcome " + user.getName());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        lblWelcome.setBounds(120, 20, 250, 30);
        add(lblWelcome);

        lblId = new JLabel("ID : " + user.getId());
        lblId.setBounds(60, 80, 300, 25);
        add(lblId);

        lblName = new JLabel("Name : " + user.getName());
        lblName.setBounds(60, 120, 300, 25);
        add(lblName);

        lblStudentId = new JLabel("Username : " + user.getStudentId());
        lblStudentId.setBounds(60, 160, 300, 25);
        add(lblStudentId);

        lblEmail = new JLabel("Email : " + user.getEmail());
        lblEmail.setBounds(60, 200, 350, 25);
        add(lblEmail);

        lblPhone = new JLabel("Phone : " + user.getPhone());
        lblPhone.setBounds(60, 240, 300, 25);
        add(lblPhone);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(40, 320, 120, 35);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(180, 320, 120, 35);
        add(btnDelete);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(320, 320, 120, 35);
        add(btnLogout);

        // Events
        btnLogout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        btnDelete.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete your account?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                deleteAccount();
            }

        });

        btnUpdate.addActionListener(e -> {
        	new UpdateFrame(user);
        	dispose();
        });
        
        setVisible(true);
    }

    private void deleteAccount() {

        UserDAO dao = new UserDAO();

        boolean status = dao.deleteUser(user.getStudentId());

        if (status) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account Deleted Successfully");

            new LoginFrame();

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Delete Account");
        }

    }

}