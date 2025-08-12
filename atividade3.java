package calculo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class atividade3 {

	private JFrame frame;
	private JTextField textNum_1;
	private JTextField textNum_2;
	private JTextField textSoma;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					atividade3 window = new atividade3();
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
	public atividade3() {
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
		
		JLabel lblNumero1 = new JLabel("Número 1:");
		lblNumero1.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNumero1.setBounds(10, 20, 68, 14);
		panel.add(lblNumero1);
		
		textNum_1 = new JTextField();
		textNum_1.setColumns(10);
		textNum_1.setBounds(87, 11, 130, 32);
		panel.add(textNum_1);
		
		JLabel lblNmero2 = new JLabel("Número 2:");
		lblNmero2.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNmero2.setBounds(10, 89, 68, 14);
		panel.add(lblNmero2);
		
		textNum_2 = new JTextField();
		textNum_2.setColumns(10);
		textNum_2.setBounds(87, 80, 130, 32);
		panel.add(textNum_2);
		
		JLabel lblResultadoDaSoma = new JLabel("Resultado da...");
		lblResultadoDaSoma.setFont(new Font("Arial", Font.PLAIN, 14));
		lblResultadoDaSoma.setBounds(10, 170, 207, 14);
		panel.add(lblResultadoDaSoma);
		
		JButton btnSomar = new JButton("Somar");
		btnSomar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResultadoDaSoma.setText("Resultado da soma:");
				
				try {
	                double Num_1 = Double.parseDouble(textNum_1.getText());
	                double Num_2 = Double.parseDouble(textNum_2.getText());

	                double soma = Num_1 + Num_2;
	                
	                textSoma.setText(String.format("%.2f", soma));
	                JOptionPane.showMessageDialog(null,String.format("A soma dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
	            } catch (NumberFormatException ex) {
	                JOptionPane.showMessageDialog(null, "Por favor, digite números válidos!","Erro",JOptionPane.ERROR_MESSAGE);
	            }
			}
		});
		btnSomar.setFont(new Font("Arial", Font.PLAIN, 14));
		btnSomar.setBounds(273, 11, 130, 33);
		panel.add(btnSomar);
		
		JButton btnSubtrair = new JButton("Subtrair");
		btnSubtrair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResultadoDaSoma.setText("Resultado da subtração:");
				
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 - Num_2;
                
                textSoma.setText(String.format("%.2f", soma));
                JOptionPane.showMessageDialog(null,String.format("A subtração dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            }
           
		});
		btnSubtrair.setFont(new Font("Arial", Font.PLAIN, 14));
		btnSubtrair.setBounds(273, 47, 130, 33);
		panel.add(btnSubtrair);
		
		JButton btnMultiplicar = new JButton("Multiplicar");
		btnMultiplicar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResultadoDaSoma.setText("Resultado da multiplicação:");
				
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 * Num_2;
                
                textSoma.setText(String.format("%.2f", soma));
                JOptionPane.showMessageDialog(null,String.format("A multiplicação dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            } 
			
		});
		btnMultiplicar.setFont(new Font("Arial", Font.PLAIN, 14));
		btnMultiplicar.setBounds(273, 90, 130, 33);
		panel.add(btnMultiplicar);
		
		JButton btnDividir = new JButton("Dividir");
		btnDividir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResultadoDaSoma.setText("Resultado da divisão:");
				
				double Num_1 = Double.parseDouble(textNum_1.getText());
                double Num_2 = Double.parseDouble(textNum_2.getText());

                double soma = Num_1 / Num_2;
                
                textSoma.setText(String.format("%.2f", soma));
                JOptionPane.showMessageDialog(null,String.format("A divisão dos dois números: %.2f", soma),"Soma",JOptionPane.INFORMATION_MESSAGE);
            }
			
		});
		btnDividir.setFont(new Font("Arial", Font.PLAIN, 14));
		btnDividir.setBounds(273, 126, 130, 33);
		panel.add(btnDividir);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResultadoDaSoma.setText("Resultado da...");
				 textNum_1.setText("");
			        textNum_2.setText("");
			        textSoma.setText("");
			}
		});
		btnLimpar.setFont(new Font("Arial", Font.PLAIN, 14));
		btnLimpar.setBounds(273, 161, 130, 33);
		panel.add(btnLimpar);
		
		JButton btnSair = new JButton("SAIR");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 System.exit(0);
			}
		});
		btnSair.setBackground(new Color(255, 0, 0));
		btnSair.setFont(new Font("Arial", Font.PLAIN, 14));
		btnSair.setBounds(273, 202, 130, 48);
		panel.add(btnSair);
		
		textSoma = new JTextField();
		textSoma.setFont(new Font("Arial", Font.PLAIN, 16));
		textSoma.setColumns(10);
		textSoma.setBounds(87, 193, 130, 55);
		panel.add(textSoma);
		
		
	}

}
