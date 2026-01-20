import java.util.ArrayList;// importing Statement of ArrayList
import java.util.List;// importing Statement of List



//  =======================================================
//   operation class this has logies and printing Statements
//   =======================================================
public class  SemicoreStore1
{    
	private String storeName; // String  storeName Variable Declaration
	private Integer operationCode;//  Integer  operationCode variable declaration
	private SemicoreInputUtil1 util1;// SemicoreInputUtil1 objectVariable declration
	private List<Product1> productDb;// list productDb  objectVariable   declaration
	 
	public SemicoreStore1()// default contructor 
	{ 
	util1    =    new SemicoreInputUtil1();//SemicoreInputUtil1 objectVariable creation
	productDb   =    new ArrayList<>();//list productDb objectVariable creation
	}
	
	public SemicoreStore1(String storeName)// contrructor with single parameter
	{
		this();   //default constructor calling in the same class
		this.storeName=storeName;//assign parameter variable  to the class member with same name
	}
	
	
	
public void displayWelcomeMessage()//displayWelcomeMessage method declaration without parameter and return type
{
System.out.println("Welocme to biggest and greatest "+storeName);
}
public void displayMenu()//displayMenu method declaration without parameter and return type
{

	System.out.println("operations  &&    codes");
	System.out.println(" Add Product         -1");
	System.out.println(" Show Products       -2");
	System.out.println(" Show All Products   -3");
	System.out.println(" modify product      -4");
	System.out.println(" remove product      -5");
}
public void collectUserChoiceOfOperation()//collectUserChoiceOfOperation  method declaration
{
	System.out.println("Enter your choice of Operation code ");
    operationCode= Integer.parseInt(util1.readInput());// operationCode initalization
}
public void performOperation()//performOperation method declaration and down Implementation
{
	switch(operationCode)
	{
		case 1:
		 System.out.println("Add New Product ");
         Long newProductbBarcode= addNewProduct();	
         	System.out.println("Produt added Sucess fully : "+newProductbBarcode);	 
		 break;
		case 2:
		 System.out.println("display All   Product  Details");
		       displayAllProduct();
		  
		 break;
		case 3:
		System.out.println("Display All product Details ");
		break;
		case 4:
		System.out.println("Modity Products Details ");
		//modifyProductById(Long.parseLong(util1.readInput()));
		break;
		case 5:
		//removeProductById(Long.parseLong(util1.readInput()));
		removeProductById(Long.parseLong(util1.readInput()))
		System.out.println("Remove Product");
		break;
		default:
		System.out.println("Enter the i  nvalid code");


	}
	
}
private Long addNewProduct()// we call the method with in the method than u make private
{
	 Product1 product= new Product1();//poja--->product1 class objectVariable creation and default constructor
	 product.setBarcode(collectProductBarcode());//  by using product obj variable.calling setBarcode (passing parameter calling collectProductBarcode())  
	 product.setName(collectProductName());
	 product.setPrice(collectProductPrice());
	 product.setType(CollectProductType());
	 product.setDiscount(collectProductDiscount());
	 insert(product);
	 return product.getBarcode();
}

private void insert(Product1 product)
{ 
      productDb.add(product);
}
private void displayAllProduct()
{ 
	   
	   for(Product1 product:productDb)
	   {
		   displayProductDetails(product);
	   }
	   
	   
	   
	   
}
//remove by chat gpt
private void removeProductById(Long barcode) 
{
    Product1 found = null;

    for (Product1 product : productDb) {
        if (product.getBarcode().equals(barcode)) {
            found = product;
            break;
        }
    }

    if (found != null) {
        productDb.remove(found);
        System.out.println("Product removed successfully: " + barcode);
    } else {
        System.out.println("Product NOT found for barcode: " + barcode);
    }
}
// remove by chat gpt


private Long collectProductBarcode()
{
	System.out.print("Enter the bar code  :  ");
	String barcodeStr =util1.readInput();
	return Long.valueOf(barcodeStr);
	//return Long.parseLong(barcodeStr);
}
private String collectProductName()
{
	System.out.print("Enter the product Name  :  ");
	String name =util1.readInput();
	//return Long.valueOf(barocodeStr);
	return name;
}
private Double collectProductPrice()
{
	System.out.print("Enter the product Price   :  ");
	String  priceStr=util1.readInput();
	//return Long.valueOf(barocodeStr);
	return Double.valueOf(priceStr);
}
private String CollectProductType()
{
	System.out.print("Enter the Product Type  :  ");
	String type =util1.readInput();
	//return Long.valueOf(barocodeStr);
	return type;
}
private String collectProductDiscount()
{
	System.out.print("Enter the product Discount :  ");
	String discountStr =util1.readInput();
	//return Long.valueOf(barocodeStr);
	return (discountStr+"%");
}

private void displayProductDetails(Product1 product)
{
	   System.out.println("=========================================");
	   System.out.println(product.getBarcode());
	   System.out.println(product.getname());
	   System.out.println(product.getPrice());
	   System.out.println(product.getType());
	   System.out.println(product.getDiscount());
	   System.out.println("=========================================");
	
}
}