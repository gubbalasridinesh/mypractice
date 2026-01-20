import java.util.ArrayList;

public class SemiCoreStore{
	
	private String storeName;
	private Integer operationCode;
	private SCEcomInputUtil util; 
	private ArrayList<Product> productsDb;
	
	public SemiCoreStore(){
		util= new SCEcomInputUtil();
		productsDb = new ArrayList<>();
	}
	
	public SemiCoreStore(String storeName){
		this();
		this.storeName = storeName;
	}
	public void displayWelcomeMessage(){
		System.out.println("Welcome To " + storeName);
	}
	
	public void displayMenu(){
		
		System.out.println("Operations 		- Codes");
		System.out.println("Add Product 			- 1");
		System.out.println("Show All Products 		- 2");
		System.out.println("Show Product 			- 3");
		System.out.println("Modify Product 			- 4");
		System.out.println("Remove Product 			- 5");
		
	}
	
	public void collectUserChoiceOfOperation(){
		System.out.println("Enter your choice of Operation code press any 1 to 5 options ");
		operationCode = Integer.parseInt(util.readInput());
	}
	
	public void performOperation(){
		switch(operationCode){
			case 1:
				System.out.println("Add New Product");
				Long newProductBarcode = addNewProduct();
				System.out.println("Product added successfully with Barcode : " + newProductBarcode);
				break;
			case 2:
				System.out.println("All Products Details");
				displayAllProducts();
				break;
			case 3:
				System.out.println("Product Details for Barcode : ");
				displayProductById(Long.parseLong(util.readInput()));
				break;
			case 4:
				System.out.println("Modify Product Details for Barcode : ");
				modifyProductById(Long.parseLong(util.readInput()));
				break;
			case 5:
				System.out.println("Remove Product Details for Barcode : ");
				removeProductById(Long.parseLong(util.readInput()));
				break;
			default:
				System.out.println("Entered invalid code of operation");
		}
	}
	
	private Long addNewProduct(){
		Product product = new Product();
		product.setBarcode(collectProductBarcode());
		product.setName(collectProductName());
		product.setPrice(collectProductPrice());
		product.setType(collectProductType());
		product.setDiscount(collectProductDiscount());
		insert(product);
		return product.getBarcode();
	}
	
	private void insert(Product product){
		productsDb.add(product);
	}
	
	private void displayAllProducts(){
		System.out.println("All Products available in Products DB");
		//for(Object productObj : productsDb){
			//Product product = (Product) productObj;
			//System.out.println("Product Barcode : " + product.getBarcode());
		//}
		for(Product product : productsDb){
			/*System.out.println("\n=======================================");
			System.out.println("Product Barcode : " + product.getBarcode());
			System.out.println("Product Name : " + product.getName());
			System.out.println("Product Price : " + product.getPrice());
			System.out.println("Product Type : " + product.getType());
			System.out.println("Product Discount :"+product.getDiscount());
			System.out.println("=======================================\n");*/
			displayProducDetails(product);			
		}
	}
	
	private void displayProductById(Long barcode){
		for(Product product : productsDb){
			if(product.getBarcode().equals(barcode)){
				displayProducDetails(product);
				 break;
			}
		}
	}
	
	private void modifyProductById(Long barcode){
		for(Product product : productsDb){
			if(product.getBarcode().equals(barcode)){
				displayProducDetails(product);
				modifyProductDetails(product);
				break;
			}
		}
	}
	
	private void modifyProductDetails(Product product){
		System.out.print("Enter New Name : " );
		String input = util.readInput();
		if(input.length() > 0)
		{
			product.setName(input);
		}
		System.out.print("Enter New Price : " );
		input = util.readInput();
		if(input.length() > 0){
			product.setPrice(Double.parseDouble(input));
		}
		System.out.print("Enter New Type : " );
		input = util.readInput();
		if(input.length() > 0){
			product.setType(input);
		}
	}
	private void removeProductById(Long barcode) 
{
    Product foundBarcode = null;

    for (Product product : productsDb) {
        if (product.getBarcode().equals(barcode)) {
            foundBarcode = product;
            break;
        }
    }

    if (foundBarcode != null) {
        productsDb.remove(foundBarcode);
        System.out.println("Product removed successfully : " + barcode);
    } else {
        System.out.println("Product NOT found for barcode: " + barcode);
    }
}
				
	
	private void displayProducDetails(Product product){
			System.out.println("\n=======================================");
			System.out.println("Product Barcode  : " + product.getBarcode());
			System.out.println("Product Name     : " + product.getName());
			System.out.println("Product Price    : " + product.getPrice());
			System.out.println("Product Type     : " + product.getType());
			System.out.println("Product Discount : "+ product.getDiscount());
			System.out.println("=======================================\n");
	}
	
	private Long collectProductBarcode(){
		System.out.print("                           Enter Product Barcode     : ");
		String barcodeStr = util.readInput();
		return Long.parseLong(barcodeStr);
	}
	
	private String collectProductName(){
		System.out.print("                           Enter Product Name        : ");
		String nameStr = util.readInput();
		return nameStr;
	}
	
	private Double collectProductPrice(){
		System.out.print("                           Enter Product Price       : ");
		String priceStr = util.readInput();
		return Double.parseDouble(priceStr);
	}
	
	private String collectProductType(){
		System.out.print("                           Enter Product Type        : ");
		String typeStr = util.readInput();
		return typeStr;
	}
	private String collectProductDiscount()
{
	    System.out.print("                           Enter the product Discount :  ");
	    String discountStr =util.readInput();
	//return Long.valueOf(barocodeStr);
	return (discountStr+"%");
}
	
}