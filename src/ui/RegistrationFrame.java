package ui;

import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import dao.UserDAO;
import model.User;

public class RegistrationFrame extends JFrame{
	public RegistrationFrame() {
		setTitle("User Registration");
		setSize(520, 450);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		
		lblName = new JLabel("Name");
		lblName.setBounds(50, 40, 100, 30);
		add(lblName);
		
		txtName = new JTextField();
		txtName.setBounds(170, 40, 200, 30);
		add(txtName);
		
		lblStudentId = new JLabel("StudentId");
		lblStudentId.setBounds(50, 90, 100, 30);
		add(lblStudentId);
		
		txtStudentId = new JTextField();
		txtStudentId.setBounds(170, 90, 200, 30);
		add(txtStudentId);
		
		lblPassword = new JLabel("Password");
		lblPassword.setBounds(50, 140, 100, 30);
		add(lblPassword);
		
		txtPassword = new JPasswordField();
		txtPassword.setBounds(170, 140, 200, 30);
		add(txtPassword);
		
		lblEmail = new JLabel("Email");
		lblEmail.setBounds(50, 190, 100, 30);
		add(lblEmail);
		
		txtEmail = new JTextField();
		txtEmail.setBounds(170, 190, 200, 30);
		add(txtEmail);
		
		lblPhone = new JLabel("Phone");
		lblPhone.setBounds(50, 240, 100, 30);
		add(lblPhone);
		
		txtPhone = new JTextField();
		txtPhone.setBounds(170, 240, 200, 30);
		add(txtPhone);
		
		btnRegister = new JButton("Register");
		btnRegister.setBounds(110, 320, 110, 35);
		add(btnRegister);
		
		btnLogin = new JButton("Back to Login");
		btnLogin.setBounds(160, 380, 160, 35);
		add(btnLogin);

		btnRegister.addActionListener(e->{
			try {
				registerUser();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		});

		btnClear = new JButton("Clear");
		btnClear.setBounds(250, 320, 110, 35);
		add(btnClear);
		
		btnClear.addActionListener(e -> clearFields());
		
		btnLogin.addActionListener(e-> {
			
			new LoginFrame();
			dispose();
		});
		setVisible(true);
		
	}
	private void registerUser() throws SQLException {
		String name = txtName.getText();
		String studentId = txtStudentId.getText();
		String password = String.valueOf(txtPassword.getPassword());
		String email = txtEmail.getText();
		String phone = txtPhone.getText();
		
		User user = new User();
		user.setName(name);
		user.setStudentId(studentId);
		user.setPassword(password);
		user.setEmail(email);
		user.setPhone(phone);
		
		UserDAO dao = new UserDAO();
		
		boolean status = dao.registerUser(user);
		
		if(status) {
			JOptionPane.showMessageDialog(this, "Registration Successfull");
			
			clearFields();
		} else {
			JOptionPane.showMessageDialog(this, "Registration Failed");
		}
	}
	
	private void clearFields() {
		txtName.setText("");
		txtStudentId.setText("");
		txtPassword.setText("");
		txtEmail.setText("");
		txtPhone.setText("");
	}
	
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
	
	private JButton btnRegister;
	private JButton btnClear;
	private JButton btnLogin;
}
