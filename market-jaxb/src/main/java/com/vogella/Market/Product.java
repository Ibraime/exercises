package com.vogella.Market;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "product")
@XmlType(propOrder = { "name", "type", "stock"})
public class Product {

	private String name;
	private String type;
	private int stock;
	
	public Product(String name, String type, int stock) {
		super();
		this.name = name;
		this.type = type;
		this.stock = stock;
	}
	
	public Product() {
		super();
	}

	
	@XmlElement(name = "name")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getStock() {
		return stock;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	
}
