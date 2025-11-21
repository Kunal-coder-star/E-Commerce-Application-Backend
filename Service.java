package shirtProject;

import java.util.*;

public class Service {
	private List<Shirt> l1=new ArrayList<>();
	private Scanner sc=new Scanner(System.in);
	
	public void addShirt(Shirt s) {
		l1.add(s);
	}
	
	public void displayAllShirts() {
		for(Shirt s: l1)
			System.out.println(s);
	}
	
	public void filterOnBrand() {
		System.out.println("Enter the Brand: ");
		String brand=sc.nextLine();
		
		int count=0;
		for(Shirt s: l1) {
			if(s.getBrand().equalsIgnoreCase(brand)) {
				System.out.println(s);
				count++;
			}
		}
		if(count==0)
			System.out.println("No such Item Found!!");
	}
	
	public void filterOnBrandAndSize() {
		System.out.println("Enter the Brand: ");
		String brand=sc.nextLine();
		System.out.println("Enter the Size: ");
		int size=sc.nextInt();
		
		int count=0;
		for(Shirt s: l1) {
			if(s.getBrand().equalsIgnoreCase(brand) && s.getSize()==size) {
				System.out.println(s);
				count++;
			}
		}
		if(count==0)
			System.out.println("No such Item Found!!");
	}
	
	public void filterOnSizeAndPrice() {
		System.out.println("Enter the Size: ");
		int size=sc.nextInt();
		System.out.println("Enter the Price: ");
		double price=sc.nextDouble();
		
		int count=0;
		for(Shirt s: l1) {
			if(s.getSize()==size && s.getPrice()==price) {
				System.out.println(s);
				count++;
			}
		}
		if(count==0)
			System.out.println("No such Item Found!!");
	}
	
	public void sortPriceLowToHigh() {
		Collections.sort(l1);
		displayAllShirts();
	}
	
	//Collections.sort(l1, (s1, s2)->(int)(s2.getPrice()-s1.getPrice()));
	public void sortPriceHighToLow() {
		Collections.sort(l1, Comparator.comparingDouble((Shirt s)->s.getPrice()).reversed());
		displayAllShirts();
	}
	
	public void listBrand() {
		Collections.sort(l1, Comparator.comparing((Shirt s)->s.getBrand()));
		String prevBrand = null;
		for(Shirt s: l1) {
			if(!s.getBrand().equalsIgnoreCase(prevBrand)) {
				System.out.println(s.getBrand());
				prevBrand=s.getBrand();
			}
		}
	}
	
	public void listSize() {
		Collections.sort(l1, Comparator.comparingInt((Shirt s)->s.getSize()));
		int prevSize = 0;
		for(Shirt s: l1) {
			if(s.getSize()!=prevSize) {
				System.out.println(s.getSize());
				prevSize=s.getSize();
			}
		}
	}
	
	public void countShirtOnUserInput() {
		System.out.println("Enter the brand name: ");
		String brand=sc.nextLine();
		int count=0;
		for(Shirt s: l1) {
			if(brand.equalsIgnoreCase(s.getBrand()))
				count++;
		}
		if(count>0)
			System.out.println("Number of "+brand+"'s shirts available is: "+count);
		else
			System.out.println("Number of "+brand+"'s shirts available is: "+count);
	}
	
	public void countShirtOfAllBrand() {
		Collections.sort(l1, Comparator.comparing((Shirt s)->s.getBrand()));
		String prevBrand = null;
		int count=0;
		for(Shirt s: l1) {
			if(!s.getBrand().equalsIgnoreCase(prevBrand)) {
				if(prevBrand!=null) {
					System.out.println(prevBrand+" -> "+count);
				}
				count=1;
			}
			else
				count++;
			prevBrand=s.getBrand();
		}
		if(prevBrand!=null)
			System.out.println(prevBrand+" -> "+count);
	}
	
	public void countShirtOfEachSize() {
		Collections.sort(l1, Comparator.comparingInt((Shirt s)->s.getSize()));
		int prevSize=0;
		int count=0;
		for(Shirt s: l1) {
			if(s.getSize()!=prevSize) {
				if(prevSize!=0) {
					System.out.println("Size: "+prevSize+" -> "+count);
				}
				count=1;
			}
			else
				count++;
			prevSize=s.getSize();
		}
		if(prevSize!=0)
			System.out.println("Size: "+prevSize+" -> "+count);
	}
	
	public void countShirtOfEachColor() {
		Collections.sort(l1, Comparator.comparing((Shirt s)->s.getColor()));
		String prevColor = null;
		int count=0;
		for(Shirt s: l1) {
			if(!s.getColor().equalsIgnoreCase(prevColor)) {
				if(prevColor!=null) {
					System.out.println(prevColor+" -> "+count);
				}
				count=1;
			}
			else
				count++;
			prevColor=s.getColor();
		}
		if(prevColor!=null)
			System.out.println(prevColor+" -> "+count);
	}

}
