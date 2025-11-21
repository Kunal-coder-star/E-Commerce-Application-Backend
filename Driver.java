package shirtProject;

public class Driver {
	public static void main(String[] args) {
		Service service=new Service();
		//===============Q.1 add Shirt========================
		service.addShirt(new Shirt("Levis", 2300, "White", 40));
		service.addShirt(new Shirt("BB   ", 2100, "White", 40));
		service.addShirt(new Shirt("Levis", 2400, "Red  ", 42));
		service.addShirt(new Shirt("PE   ", 3300, "Back ", 38));
		service.addShirt(new Shirt("Levis", 4300, "Blue ", 40));
		
		//===============Q.2 access All Shirt========================
		System.out.println("=========Q.2 Access all shirt==========");
		service.displayAllShirts();
		
		//===============Q.3 Filter on Brand===========================
		System.out.println("=========Q.3 Access all shirt on brand========");
		service.filterOnBrand();
		
		//===============Q.4 Filter on Brand & Size====================
		System.out.println("=========Q.4 Access all shirt on brand & size==========");
		service.filterOnBrandAndSize();
				
		//===============Q.5 Filter on Size & Price====================
		System.out.println("=========Q.5 Access all shirt on size & price==========");	
		service.filterOnSizeAndPrice();
		
		//===============Q.6 Sort all shirts on price low to high======
		System.out.println("=========Q.6 Sort all shirts on price low to high======");
		service.sortPriceLowToHigh();
		
		//===============Q.7 Sort all shirts on price high to low======
		System.out.println("=========Q.7 Sort all shirts on price high to low======");
		service.sortPriceHighToLow();
		
		//===============Q.8 List all the brands available=============
		System.out.println("=========Q.8 List all available brands=================");
		service.listBrand();
		
		//===============Q.9 List all the size available=============
		System.out.println("=========Q.9 List all available size=================");
		service.listSize();
		
		//===============Q.10 Count the number shirts available for particular brand===========
		System.out.println("=======Q.10 Count number of shirts of particular brand====");
		service.countShirtOnUserInput();
		
		//===============Q.10 Count the number shirts available for all brand===========
		System.out.println("=======Q.10 Count number of shirts of all brand===========");
		service.countShirtOfAllBrand();
		
		//===============Q.11 Count the number of shirts available in each size=========
		System.out.println("=======Q.11 Count the number of shirts of each size=======");
		service.countShirtOfEachSize();
		
		//===============Q.12 Count the number of shirts available in each color=======
		System.out.println("=======Q.12 Count the number of shirts of each color=====");
		service.countShirtOfEachColor();
		
	}

}
