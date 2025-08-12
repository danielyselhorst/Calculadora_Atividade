package calculo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;

public class atividde2 {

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
					atividde2 window = new atividde2();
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
	public atividde2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Número 1:");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel.setBounds(24, 28, 79, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Número 2:");
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(24, 91, 79, 20);
		panel.add(lblNewLabel_1);
		
		textNum_1 = new JTextField();
		textNum_1.setBounds(107, 25, 130, 32);
		panel.add(textNum_1);
		textNum_1.setColumns(10);
		
		textNum_2 = new JTextField();
		textNum_2.setBounds(107, 85, 130, 32);
		panel.add(textNum_2);
		textNum_2.setColumns(10);
		
		JButton btnNewButton = new JButton("SAIR");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton.setFont(new Font("Arial", Font.PLAIN, 13));
		btnNewButton.setBackground(new Color(255, 0, 0));
		btnNewButton.setBounds(107, 147, 130, 47);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Soma");
		btnNewButton_1.addActionListener(new ActionListener() {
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
		btnNewButton_1.setFont(new Font("Arial", Font.PLAIN, 13));
		btnNewButton_1.setBounds(294, 24, 130, 33);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Subtrai");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 - Num_2;

                JOptionPane.showMessageDialog(null,String.format("A subtração dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            }
           
			}
		);
		btnNewButton_2.setFont(new Font("Arial", Font.PLAIN, 13));
		btnNewButton_2.setBounds(294, 78, 130, 33);
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Multiplica");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 * Num_2;

                JOptionPane.showMessageDialog(null,String.format("A soma dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            } 
		});
		btnNewButton_3.setFont(new Font("Arial", Font.PLAIN, 13));
		btnNewButton_3.setBounds(294, 134, 130, 33);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_3_1 = new JButton("Divide");
		btnNewButton_3_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 / Num_2;

                JOptionPane.showMessageDialog(null,String.format("A soma dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            }
			
		});
		btnNewButton_3_1.setFont(new Font("Arial", Font.PLAIN, 13));
		btnNewButton_3_1.setBounds(294, 185, 130, 33);
		panel.add(btnNewButton_3_1);
	}
}
