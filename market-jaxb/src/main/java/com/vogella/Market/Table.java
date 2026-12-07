package com.vogella.Market;

import javax.swing.JTable;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
public class Table {
	private static final String MARKET_XML = "./market-jaxb.xml";
	 
	public static void main(String[] args) throws JAXBException, IOException{
		
		JTable table = new JTable();
		Object[] columns = {"Producto", "Tipo", "En Stock"};
		DefaultTableModel model = new DefaultTableModel();
		
		JFrame frame = new JFrame("Market Example");
		frame.getContentPane().setBackground(new Color(0,0,0));
		frame.getContentPane().setForeground(Color.WHITE);
		frame.setBounds(100,100,820,545);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setLocationRelativeTo(null);
		
		model.setColumnIdentifiers(columns);
		table.setModel(model);
		
		table.setBackground(Color.white);
		table.setForeground(Color.black);
		table.setSelectionBackground(Color.red);
		table.setGridColor(Color.red);
		table.setSelectionForeground(Color.white);
		table.setFont(new Font("Tahoma", Font.PLAIN,17));
		table.setRowHeight(30);
		table.setAutoCreateRowSorter(true);
		
		JScrollPane pane = new JScrollPane(table);
		pane.setForeground(Color.red);
		pane.setBackground(Color.white);
		pane.setBounds(10,10,784,274);
		frame.getContentPane().add(pane);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setBounds(10, 295, 784, 200);
		frame.getContentPane().add(lblNewLabel);
		
		Object[] row = new Object[4];
		/////
		ArrayList productList = new ArrayList<Product>();

        // create Products
        Product product1 = new Product("Manzana","Fruta",67);
        productList.add(product1);
        
        Product product2 = new Product("El Señor de los Anillos","Libro",30);
        productList.add(product2);
        
        Product product3 = new Product("Guantes de Plástico","Limpieza",54);
        productList.add(product3);
        
        Product product4 = new Product("Pizza de Atún","Comida Preparada",70);
        productList.add(product4);

        Market market = new Market("HiperDino", "Las Palmas", productList);
        

        // create JAXB context and instantiate marshaller
        JAXBContext context = JAXBContext.newInstance(Market.class);
        Marshaller m = context.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

        // Write to System.out
        m.marshal(market, System.out);

        // Write to File
        m.marshal(market, new File(MARKET_XML));

        // get variables from our xml file, created before
        System.out.println();
        System.out.println("Output from our XML File: ");
        Unmarshaller um = context.createUnmarshaller();
        Market market2 = (Market) um.unmarshal(new FileReader(MARKET_XML));
        List<Product> list = market2.getProductsList();
        
        for (Product product : list) {
            System.out.println("Producto: " + product.getName() + " - "
                    + product.getStock() + " en Stock");
            
            row[0]=product.getName();
    		row[1]=product.getType();
    		row[2]=product.getStock();
    		model.addRow(row);
    		
    		lblNewLabel.setText(lblNewLabel.getText() + "Producto: " + product.getName() + " - "
                    + product.getStock() + " en Stock" + "<br/>");
        }
        lblNewLabel.setText("<html>" + lblNewLabel.getText() + "</html>");
		/////
		frame.setVisible(true);
	}
}
