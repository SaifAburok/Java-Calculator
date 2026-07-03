import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class caiculatorJfram extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		try { 
		    com.formdev.flatlaf.FlatDarkLaf.setup(); // فتفعيل الثيم الغامق العصري لواجهة البنامج
		    
		    // سطر التحكم بانحناء حواف الأزرار (رقم 15 يعني حواف دائرية مودرن وناعمة)
		    javax.swing.UIManager.put("Button.arc", 15);
		    
		} catch( Exception ex ) {}// في حال حدوث غلط في تحميل الثيم سيتم تجاهلاها ويعمل البرنامج بشكل الافتراضي 

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					caiculatorJfram frame = new caiculatorJfram();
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
	public caiculatorJfram() {
		setFont(new Font("Dialog", Font.BOLD, 24));
		setForeground(Color.DARK_GRAY);
		setTitle("Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 483, 391);
		try {
		    java.awt.Image img = javax.imageio.ImageIO.read(getClass().getResource("/images/images.jpg"));
		    setIconImage(img);
		} catch (Exception ex) {
		    ex.printStackTrace();
		}

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel oldvalue = new JLabel("");
		
		oldvalue.setBounds(12, 13, 320, 26);
		
		oldvalue.setHorizontalAlignment(SwingConstants.RIGHT);

	

		oldvalue.setFont(new Font("Tahoma", Font.BOLD, 18));
		contentPane.add(oldvalue);
		
		JLabel op = new JLabel("");
		op.setBounds(340, 13, 20, 26);
		op.setHorizontalAlignment(SwingConstants.RIGHT);
		op.setFont(new Font("Tahoma", Font.BOLD, 18));
		contentPane.add(op);
		
		JLabel newvalue = new JLabel("0");
		newvalue.setBounds(12, 52, 348, 47);
		newvalue.setHorizontalAlignment(SwingConstants.RIGHT);
		newvalue.setFont(new Font("Tahoma", Font.BOLD, 18));
		contentPane.add(newvalue);
		
		JButton btnNewButton_3 = new JButton("0");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "0" : newvalue.getText() + "0");

			}
		});
		btnNewButton_3.setForeground(Color.WHITE);
		btnNewButton_3.setBackground(Color.BLACK);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_3.setBounds(6, 278, 225, 66);
		contentPane.add(btnNewButton_3);
		
		JButton button_3 = new JButton("9");
		button_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "9" : newvalue.getText() + "9");

			}
		});
		button_3.setForeground(Color.WHITE);
		button_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_3.setBackground(Color.BLACK);
		button_3.setBounds(236, 173, 111, 32);
		contentPane.add(button_3);
		
		JButton button_4 = new JButton("6");
		button_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "6" : newvalue.getText() + "6");

			}
		});
		button_4.setForeground(Color.WHITE);
		button_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_4.setBackground(Color.BLACK);
		button_4.setBounds(236, 209, 111, 32);
		contentPane.add(button_4);
		
		JButton button = new JButton("8");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "8" : newvalue.getText() + "8");

			}
		});
		button.setForeground(Color.WHITE);
		button.setFont(new Font("Tahoma", Font.BOLD, 18));
		button.setBackground(Color.BLACK);
		button.setBounds(120, 173, 111, 32);
		contentPane.add(button);
		
		JButton button_5 = new JButton("7");
		button_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "7" : newvalue.getText() + "7");

				
			}
		});
		button_5.setForeground(Color.WHITE);
		button_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_5.setBackground(Color.BLACK);
		button_5.setBounds(6, 173, 111, 32);
		contentPane.add(button_5);
		
		JButton button_10 = new JButton("5");
		button_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "5" : newvalue.getText() + "5");

			}
		});
		button_10.setForeground(Color.WHITE);
		button_10.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_10.setBackground(Color.BLACK);
		button_10.setBounds(120, 209, 111, 32);
		contentPane.add(button_10);
		
		JButton button_11 = new JButton("4");
		button_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "4" : newvalue.getText() + "4");

			}
		});
		button_11.setForeground(Color.WHITE);
		button_11.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_11.setBackground(Color.BLACK);
		button_11.setBounds(6, 209, 111, 32);
		contentPane.add(button_11);
		
		JButton button_1 = new JButton("2");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "2" : newvalue.getText() + "2");

			}
		});
		button_1.setForeground(Color.WHITE);
		button_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_1.setBackground(Color.BLACK);
		button_1.setBounds(120, 244, 111, 32);
		contentPane.add(button_1);
		
		JButton button_2 = new JButton("3");
		button_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "3" : newvalue.getText() + "3");

			}
		});
		button_2.setForeground(Color.WHITE);
		button_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_2.setBackground(Color.BLACK);
		button_2.setBounds(236, 244, 111, 32);
		contentPane.add(button_2);
		
		JButton button_6 = new JButton("1");
		button_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText(newvalue.getText().equals("0") ? "1" : newvalue.getText() + "1");

			}
		});
		button_6.setForeground(Color.WHITE);
		button_6.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_6.setBackground(Color.BLACK);
		button_6.setBounds(6, 244, 111, 32);
		contentPane.add(button_6);
		
		JButton button_7 = new JButton("+/-");
		button_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		button_7.setForeground(Color.WHITE);
		button_7.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_7.setBackground(Color.BLACK);
		button_7.setBounds(6, 139, 111, 32);
		contentPane.add(button_7);
		
		JButton btnC = new JButton("c");
		btnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				newvalue.setText("0");
				oldvalue.setText("0");
				op.setText("");

			}
		});
		btnC.setForeground(Color.WHITE);
		btnC.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnC.setBackground(Color.BLACK);
		btnC.setBounds(120, 139, 111, 32);
		contentPane.add(btnC);
		
		JButton button_9 = new JButton("<-");
		button_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String currentText = newvalue.getText();

				// إذا كانت الشاشة تحتوي على رقم واحد فقط أو فارغة، نعيدها إلى "0"
				if (currentText.length() <= 1 || currentText.equals("Error")) {
				    newvalue.setText("0");
				} else {
				    // قص وحذف آخر حرف أو رقم من النص المعروض
				    newvalue.setText(currentText.substring(0, currentText.length() - 1));
				}

			}
		});
		button_9.setForeground(Color.WHITE);
		button_9.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_9.setBackground(Color.BLACK);
		button_9.setBounds(236, 139, 111, 32);
		contentPane.add(button_9);
		
		JButton button_8 = new JButton("/");
		button_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				oldvalue.setText(newvalue.getText());
				op.setText("/");
				newvalue.setText("0");

			}
		});
		button_8.setForeground(Color.WHITE);
		button_8.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_8.setBackground(Color.BLACK);
		button_8.setBounds(349, 139, 111, 32);
		contentPane.add(button_8);
		
		JButton button_12 = new JButton("-");
		button_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				oldvalue.setText(newvalue.getText());
				op.setText("-");
				newvalue.setText("0");

			}
		});
		button_12.setForeground(Color.WHITE);
		button_12.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_12.setBackground(Color.BLACK);
		button_12.setBounds(349, 173, 111, 32);
		contentPane.add(button_12);
		
		JButton button_13 = new JButton("+");
		button_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				oldvalue.setText(newvalue.getText());
				op.setText("+");
				newvalue.setText("0");

			}
		});
		button_13.setForeground(Color.WHITE);
		button_13.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_13.setBackground(Color.BLACK);
		button_13.setBounds(349, 209, 111, 32);
		contentPane.add(button_13);
		
		JButton button_14 = new JButton("*");
		button_14.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				oldvalue.setText(newvalue.getText());
				op.setText("*");
				newvalue.setText("0");

			}
		});
		button_14.setForeground(Color.WHITE);
		button_14.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_14.setBackground(Color.BLACK);
		button_14.setBounds(349, 244, 111, 32);
		contentPane.add(button_14);
		
		JButton button_15 = new JButton(".");
		button_15.setForeground(Color.WHITE);
		button_15.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_15.setBackground(Color.BLACK);
		button_15.setBounds(236, 278, 111, 66);
		contentPane.add(button_15);
		
		JButton button_16 = new JButton("=");
		button_16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1 = Double.parseDouble(oldvalue.getText());
				double num2 = Double.parseDouble(newvalue.getText());
				double res = 0;
				String oper = op.getText();

				if (oper.equals("+")) res = num1 + num2;
				else if (oper.equals("-")) res = num1 - num2;
				else if (oper.equals("*")) res = num1 * num2;
				else if (oper.equals("/")) {
				    if (num2 != 0) res = num1 / num2;
				    else {
				        newvalue.setText("Error");
				        return;
				    }
				}
				newvalue.setText(String.valueOf(res));
				oldvalue.setText("0");
				op.setText("");

			}
		});
		button_16.setForeground(Color.WHITE);
		button_16.setFont(new Font("Tahoma", Font.BOLD, 18));
		button_16.setBackground(Color.BLACK);
		button_16.setBounds(349, 278, 111, 66);
		contentPane.add(button_16);
	}
	
}
