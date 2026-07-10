package ui;

import java.sql.SQLException;

import javax.swing.*;
import dao.UserDAO;
import model.User;

public class UpdateFrame extends JFrame {

    private User user;

    private JLabel lblTitle;
    private JLabel lblName;
    private JLabel lblStudentId;
    private JLabel lblPassword;
    private JLabel lblEmail;
    private JLabel lblPhone;

    private JTextField txtName;
    private JTextField txtStudentId;
    private JPasswordField txtPassword;
    private JTextField txtEmail;
    private JTextField txtPhone;

    private JButton btnUpdate;
    private JButton btnCancel;

    public UpdateFrame(User user) {

        this.user = user;

        setTitle("Update Profile");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        lblTitle = new JLabel("UPDATE PROFILE");
        lblTitle.setBounds(170, 15, 180, 30);
        add(lblTitle);

        lblName = new JLabel("Name");
        lblName.setBounds(50, 70, 100, 30);
        add(lblName);

        txtName = new JTextField(user.getName());
        txtName.setBounds(170, 70, 220, 30);
        add(txtName);

        lblStudentId = new JLabel("StudentId");
        lblStudentId.setBounds(50, 120, 100, 30);
        add(lblStudentId);

        txtStudentId = new JTextField(user.getStudentId());
        txtStudentId.setBounds(170, 120, 220, 30);
        txtStudentId.setEditable(false);
        add(txtStudentId);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(50, 170, 100, 30);
        add(lblPassword);

        txtPassword = new JPasswordField(user.getPassword());
        txtPassword.setBounds(170, 170, 220, 30);
        add(txtPassword);

        lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 220, 100, 30);
        add(lblEmail);

        txtEmail = new JTextField(user.getEmail());
        txtEmail.setBounds(170, 220, 220, 30);
        add(txtEmail);

        lblPhone = new JLabel("Phone");
        lblPhone.setBounds(50, 270, 100, 30);
        add(lblPhone);

        txtPhone = new JTextField(user.getPhone());
        txtPhone.setBounds(170, 270, 220, 30);
        add(txtPhone);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(90, 360, 120, 35);
        add(btnUpdate);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(250, 360, 120, 35);
        add(btnCancel);

        btnUpdate.addActionListener(e -> {
			try {
				updateUser();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		});

        btnCancel.addActionListener(e -> {
            new DashboardFrame(user);
            dispose();
        });

        setVisible(true);
    }

    private void updateUser() throws SQLException {

        user.setName(txtName.getText());
        user.setPassword(String.valueOf(txtPassword.getPassword()));
        user.setEmail(txtEmail.getText());
        user.setPhone(txtPhone.getText());

        UserDAO dao = new UserDAO();

        boolean status = dao.updateUser(user);

        if (status) {

            JOptionPane.showMessageDialog(this,
                    "Profile Updated Successfully");

            new DashboardFrame(user);

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Profile Update Failed");

        }

    }

}