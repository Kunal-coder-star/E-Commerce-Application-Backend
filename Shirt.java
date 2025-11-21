package shirtProject;

public class Shirt implements Comparable<Shirt>{
	private String brand;
	private double price;
	private String color;
	private int size;
	
	Shirt(){
		
	}

	public Shirt(String brand, double price, String color, int size) {
		this.brand = brand;
		this.price = price;
		this.color = color;
		this.size = size;
	}
	
	public String toString() {
		return "Brand: "+brand+"\tPrice: "+price+"\tColor: "+color+"\tSize: "+size;
	}
	
	public String getBrand() {
		return brand;
	}

	public double getPrice() {
		return price;
	}

	public String getColor() {
		return color;
	}

	public int getSize() {
		return size;
	}
	
	public int compareTo(Shirt s) {
		return Double.compare(this.getPrice(), s.getPrice());
	}
	
	
	
	
}