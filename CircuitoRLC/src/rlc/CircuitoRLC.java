package rlc;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JEditorPane;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CircuitoRLC extends JFrame {

	private static final float ZrE = 0;
	private static final float ZiM = 0;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
				
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CircuitoRLC frame = new CircuitoRLC();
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
	public CircuitoRLC() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCalculadoraCircuitoRlc = new JLabel("Calculadora Circuito RLC");
		lblCalculadoraCircuitoRlc.setBounds(127, -24, 200, 60);
		contentPane.add(lblCalculadoraCircuitoRlc);
		
		JLabel lblRez = new JLabel("Re(Z):");
		lblRez.setBounds(45, 21, 70, 15);
		contentPane.add(lblRez);
		
		JLabel lblImz = new JLabel("Im(Z):");
		lblImz.setBounds(233, 21, 70, 15);
		contentPane.add(lblImz);
		
		//Criando as variavéis de inserção
		
		//Label1
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(120, 65, 70, 15);
		contentPane.add(lblNewLabel);
		//Label2
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setBounds(303, 65, 70, 15);
		contentPane.add(lblNewLabel_1);
		
		/* Parte Real da Impedância*/
		
		textField = new JTextField();
		textField.setBounds(101, 21, 114, 19);
		contentPane.add(textField);
		textField.setColumns(10);
		textField.addActionListener((ActionListener) new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{				
				String zre = textField.getText();
				Inserção zref = new Inserção();
				zref.setZRE(zre);
			}
		});
		
		/* Parte Imaginária da Impedância*/
		
		textField_1 = new JTextField();
		textField_1.setBounds(293, 21, 114, 19);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		textField_1.addActionListener((ActionListener) new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				String zim = textField_1.getText();
				Inserção zimf = new Inserção();
				zimf.setZIM(zim);
			}
		});
		
		//Voltagem
		

			
		
		textField_2 = new JTextField();
		textField_2.setBounds(101, 106, 114, 19);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(293, 106, 114, 19);
		contentPane.add(textField_3);
		textField_3.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("V");
		lblNewLabel_2.setBounds(79, 106, 19, 15);
		contentPane.add(lblNewLabel_2);
		
		// Calculando...
		
		

		
	}
}

