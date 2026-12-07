package com.vogella.Market;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(namespace = "com.vogella.xml.jaxb.gradle.model")
public class Market {
	
	@XmlElementWrapper(name = "productList")
    @XmlElement(name = "product")
	private List<Product> productList;
    private String name;
    private String location;
    
    
    
	public Market(String name, String location, List<Product> productList) {
		super();
		this.name = name;
		this.location = location;
		this.productList = productList;
	}
	
	public Market(){
		super();
	}
	
	
	public List<Product> getProductsList() {
		return productList;
	}

	public void setProductList(List<Product> productList) {
		this.productList = productList;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
    

}
