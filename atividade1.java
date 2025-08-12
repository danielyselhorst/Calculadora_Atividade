package calculo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class atividade1 {

	private JFrame frame;
	private JTextField textNum_1;
	private JTextField textNum_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					atividade1 window = new atividade1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public atividade1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setForeground(new Color(0, 128, 192));
		frame.getContentPane().setBackground(new Color(218, 218, 218));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Número 1:");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel.setBounds(73, 67, 73, 29);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Número 2:");
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(73, 128, 73, 21);
		frame.getContentPane().add(lblNewLabel_1);
		
		textNum_1 = new JTextField();
		textNum_1.setBounds(160, 67, 197, 29);
		frame.getContentPane().add(textNum_1);
		textNum_1.setColumns(10);
		
		textNum_2 = new JTextField();
		textNum_2.setBounds(160, 124, 197, 29);
		frame.getContentPane().add(textNum_2);
		textNum_2.setColumns(10);
		
		JButton Button = new JButton("Calcula Soma");
	    Button.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            try {
	                double Num_1 = Double.parseDouble(textNum_1.getText());
	                double Num_2 = Double.parseDouble(textNum_2.getText());

	                double soma = Num_1 + Num_2;

	                JOptionPane.showMessageDialog(null,String.format("A soma dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
	            } catch (NumberFormatException ex) {
	                JOptionPane.showMessageDialog(null, "Por favor, digite números válidos!","Erro",JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    });

		Button.setForeground(new Color(0, 0, 0));
		Button.setFont(new Font("Arial", Font.PLAIN, 13));
		Button.setBounds(225, 187, 132, 29);
		frame.getContentPane().add(Button);
	}
}
