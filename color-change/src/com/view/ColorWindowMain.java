package com.view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.data.DataConnection;
import com.db4o.ObjectContainer;
import com.db4o.query.Predicate;
import com.domain.Colors;
import java.awt.Font;

@SuppressWarnings("serial")
public class ColorWindowMain extends JFrame {

	private JPanel contentPane;
	private ObjectContainer db = DataConnection.getInstance();
	private JTextField txtColor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ColorWindowMain frame = new ColorWindowMain();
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
	public ColorWindowMain() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 862, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		JButton btnChange = new JButton("Go");
		btnChange.setFont(new Font("Tahoma", Font.PLAIN, 37));
		btnChange.setBackground(Color.LIGHT_GRAY);
		btnChange.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				changeColor();
			}
		});
		
		contentPane.getRootPane().setDefaultButton(btnChange);
		
		txtColor = new JTextField();
		txtColor.setFont(new Font("Tahoma", Font.PLAIN, 37));
		txtColor.setColumns(10);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.DARK_GRAY);
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(65)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(txtColor)
								.addComponent(panel, GroupLayout.DEFAULT_SIZE, 672, Short.MAX_VALUE)))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(349)
							.addComponent(btnChange, GroupLayout.PREFERRED_SIZE, 107, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(99, Short.MAX_VALUE))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(23)
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
					.addGap(46)
					.addComponent(txtColor, GroupLayout.PREFERRED_SIZE, 64, GroupLayout.PREFERRED_SIZE)
					.addGap(40)
					.addComponent(btnChange, GroupLayout.PREFERRED_SIZE, 52, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(126, Short.MAX_VALUE))
		);
		
		JLabel lblNombre = new JLabel("Write a color name");
		lblNombre.setForeground(Color.WHITE);
		panel.add(lblNombre);
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 68));
		lblNombre.setBackground(Color.WHITE);
		contentPane.setLayout(gl_contentPane);
	}
	
	void changeColor(){
		List<Colors> colors = db.query(new Predicate<Colors>() {
			public boolean match(Colors c) {
				return c.getName().equals(txtColor.getText().toLowerCase());
			}
		});
		
		if(colors.size()>0){
			switch(colors.get(0).getName())
			{
				case "blue" : contentPane.setBackground(Color.BLUE); break; 
				case "red" : contentPane.setBackground(Color.RED); break; 
				case "green" : contentPane.setBackground(Color.GREEN); break; 
				case "cyan" : contentPane.setBackground(Color.CYAN); break; 
			    case "white" : contentPane.setBackground(Color.WHITE); break; 
				case "black" : contentPane.setBackground(Color.BLACK); break; 
			    case "gray" : contentPane.setBackground(Color.GRAY); break; 
			    case "orange" : contentPane.setBackground(Color.ORANGE); break; 
				case "yellow" : contentPane.setBackground(Color.YELLOW); break; 	 
				case "magenta" : contentPane.setBackground(Color.MAGENTA); break; 
				case "pink" : contentPane.setBackground(Color.PINK); break; 
			}
		}else{
			JOptionPane.showMessageDialog(contentPane,"We don't have that color.. try red, blue, green, cyan, pink, yellow, orange, magenta, white, black or gray");
		}
		txtColor.setText("");
	}
}
