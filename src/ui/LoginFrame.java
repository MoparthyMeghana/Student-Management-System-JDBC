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

public class LoginFrame extends JFrame{
	public LoginFrame() {
		setTitle("User Login");
		setSize(450, 350);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		setResizable(false);
		
		lblStudentId = new JLabel("StudentId");
		lblStudentId.setBounds(50, 50, 100, 30);
		add(lblStudentId);

		txtStudentId = new JTextField();
		txtStudentId.setBounds(170, 50, 180, 30);
		add(txtStudentId);
		
		lblPassword = new JLabel("Password");
		lblPassword.setBounds(50, 110, 100, 30);
		add(lblPassword);

		txtPassword = new JPasswordField();
		txtPassword.setBounds(170, 110, 180, 30);
		add(txtPassword);
		
		btnLogin = new JButton("Login");
		btnLogin.setBounds(150, 170, 120, 35);
		add(btnLogin);

		lblNewUser = new JLabel("New User?");
		lblNewUser.setBounds(160, 235, 100, 25);
		add(lblNewUser);

		btnRegister = new JButton("Register Here");
		btnRegister.setBounds(135, 240, 160, 35);
		add(btnRegister);
		
		btnRegister.addActionListener(e -> {

		    new RegistrationFrame();

		    dispose();

		});
		
		btnLogin.addActionListener(e -> {
			try {
				loginUser();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		});
		
		setVisible(true);
	}
	private JLabel lblStudentId;
	private JLabel lblPassword;
	
	private JTextField txtStudentId;
	private JPasswordField txtPassword;
	
	private JButton btnLogin;
	private JLabel lblNewUser;
	private JButton btnRegister;
	
	
	
	private void loginUser() throws SQLException {
		String studentId = txtStudentId.getText();
		String password = String.valueOf(txtPassword.getPassword());
		
		UserDAO dao = new UserDAO();
		User user = dao.loginUser(studentId, password);
		if(user != null) {
//			JOptionPane.showMessageDialog(this, "welcome, " + user.getName());
			new DashboardFrame(user);
			dispose();
		} else {
			JOptionPane.showMessageDialog(this, "invalid username or password");
		}
	}

}
