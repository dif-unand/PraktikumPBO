package view;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import error.ValidationException;
import model.User;
import service.LoginService;
import util.ValidationUtil;


public class LoginForm extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField username;
	private JPasswordField passwordField;
	JButton btnLogin;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Login Form");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(180, 29, 97, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Username");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.PLAIN, 10));
		lblNewLabel_1.setBounds(116, 61, 86, 16);
		contentPane.add(lblNewLabel_1);
		
		username = new JTextField();
		username.setBounds(116, 77, 240, 36);
		contentPane.add(username);
		username.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Password");
		lblNewLabel_2.setFont(new Font("Lucida Grande", Font.PLAIN, 10));
		lblNewLabel_2.setBounds(116, 123, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(116, 141, 240, 36);
		contentPane.add(passwordField);
		
		btnLogin = new JButton("Login");
		btnLogin.setBounds(116, 189, 240, 36);
		contentPane.add(btnLogin);
		
		btnLogin.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent ae) {
		String userValue = username.getText();
		char[] pswd = passwordField.getPassword();
		String passValue = new String(pswd);
		
		System.out.println("Username = " + userValue + " & Password = " + passValue); 
		
		// Create user object
		User user = new User("", userValue, passValue);
		
		try {
			ValidationUtil.validate(user);
			
			// Authenticate user
			LoginService loginService = new LoginService();
			if(loginService.authenticate(user)) {
				System.out.println("Login successful!");
			}
			else {
				System.out.println("Invalid username or password.");
			}
			
		} catch (ValidationException | NullPointerException exception) {
			// TODO: handle exception
			System.out.println("Data tidak valid : " + exception.getMessage());
		} finally {
			System.out.println("Selalu di eksekusi");
		}
	}
}
