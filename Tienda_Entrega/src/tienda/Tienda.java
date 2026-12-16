package tienda;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Tienda { 

	private JFrame frmTienda;
	
	String hallarPrecio(String n1, String n2, String n3) {
		int num1 = Integer.parseInt(n1);
		int num2 = Integer.parseInt(n2);
		int num3 = Integer.parseInt(n3);
		int precio = (num1 * 10) + (num2 * 15) + (num3 * 35);
		return String.valueOf(precio);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			
			public void run() {
				try {
					Tienda window = new Tienda();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tienda() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Tienda");
		frmTienda.getContentPane().setBackground(new Color(0, 250, 154));
		frmTienda.getContentPane().setLayout(null);
		
		
		JLabel lblCami = new JLabel("Camisetas:");
		lblCami.setBounds(40, 61, 99, 17);
		frmTienda.getContentPane().add(lblCami);
		
		JLabel lblPant = new JLabel("Pantalones:");
		lblPant.setBounds(40, 100, 99, 17);
		frmTienda.getContentPane().add(lblPant);
		
		JLabel lblChaq = new JLabel("Chaquetas:");
		lblChaq.setBounds(40, 140, 99, 17);
		frmTienda.getContentPane().add(lblChaq);
		
		JTextArea textAreaCami = new JTextArea();
		textAreaCami.setBounds(180, 56, 33, 27);
		frmTienda.getContentPane().add(textAreaCami);
		
		JTextArea textAreaPant = new JTextArea();
		textAreaPant.setBounds(180, 95, 33, 27);
		frmTienda.getContentPane().add(textAreaPant);
		
		JTextArea textAreaChaq = new JTextArea();
		textAreaChaq.setBounds(180, 135, 33, 27);
		frmTienda.getContentPane().add(textAreaChaq);
		
		JButton buttonLessCa = new JButton("-");
		buttonLessCa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num1 = Integer.parseInt(textAreaCami.getText());
				num1--;
				if (num1 <= 0) {
					num1 = 0;
				}
				textAreaCami.setText(String.valueOf(num1));
			}
		});
		buttonLessCa.setBounds(119, 56, 49, 27);
		frmTienda.getContentPane().add(buttonLessCa);
		
		JButton buttonLessPa = new JButton("-");
		buttonLessPa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num2 = Integer.parseInt(textAreaPant.getText());
				num2--;
				if (num2 <= 0) {
					num2 = 0;
				}
				textAreaPant.setText(String.valueOf(num2));
			}
		});
		buttonLessPa.setBounds(119, 95, 49, 27);
		frmTienda.getContentPane().add(buttonLessPa);
		
		JButton buttonLessCh = new JButton("-");
		buttonLessCh.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num3 = Integer.parseInt(textAreaChaq.getText());
				num3--;
				if (num3 <= 0) {
					num3 = 0;
				}
				textAreaChaq.setText(String.valueOf(num3));
			}
		});
		buttonLessCh.setBounds(119, 135, 49, 27);
		frmTienda.getContentPane().add(buttonLessCh);
		
		JButton buttonPlusCa = new JButton("+");
		buttonPlusCa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num1 = Integer.parseInt(textAreaCami.getText());
				num1++;
				textAreaCami.setText(String.valueOf(num1));
			}
		});
		buttonPlusCa.setBounds(226, 56, 49, 27);
		frmTienda.getContentPane().add(buttonPlusCa);
		
		JButton buttonPlusPa = new JButton("+");
		buttonPlusPa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num2 = Integer.parseInt(textAreaPant.getText());
				num2++;
				textAreaPant.setText(String.valueOf(num2));
			}
		});
		buttonPlusPa.setBounds(226, 95, 49, 27);
		frmTienda.getContentPane().add(buttonPlusPa);
		
		JButton buttonPlusCh = new JButton("+");
		buttonPlusCh.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int num3 = Integer.parseInt(textAreaChaq.getText());
				num3++;
				textAreaChaq.setText(String.valueOf(num3));
			}
		});
		buttonPlusCh.setBounds(226, 135, 49, 27);
		frmTienda.getContentPane().add(buttonPlusCh);
		
		
		
		JLabel lblCamiPrecio = new JLabel("(10€ cada una)");
		lblCamiPrecio.setBounds(293, 61, 105, 17);
		frmTienda.getContentPane().add(lblCamiPrecio);
		
		JLabel lblPantPrecio = new JLabel("(15€ cada uno)");
		lblPantPrecio.setBounds(293, 100, 105, 17);
		frmTienda.getContentPane().add(lblPantPrecio);
		
		JLabel lblChaqPrecio = new JLabel("(35€ cada una)");
		lblChaqPrecio.setBounds(293, 140, 105, 17);
		frmTienda.getContentPane().add(lblChaqPrecio);
		
		JLabel lblPrecioFinal = new JLabel("0");
		lblPrecioFinal.setHorizontalAlignment(SwingConstants.CENTER);
		lblPrecioFinal.setBounds(164, 243, 60, 17);
		frmTienda.getContentPane().add(lblPrecioFinal);
		
		JButton btnComprar = new JButton("Comprar");
		btnComprar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				lblPrecioFinal.setText(hallarPrecio(textAreaCami.getText()
						, textAreaPant.getText(), textAreaChaq.getText()));
			}
		});
		btnComprar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnComprar.setBounds(144, 191, 105, 27);
		frmTienda.getContentPane().add(btnComprar);
		
		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotal.setBounds(99, 243, 60, 17);
		frmTienda.getContentPane().add(lblTotal);
		
		
		
		JLabel lblEuro = new JLabel("€");
		lblEuro.setBounds(226, 243, 60, 17);
		frmTienda.getContentPane().add(lblEuro);
		frmTienda.setBounds(100, 100, 431, 342);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
