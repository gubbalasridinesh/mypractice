public class Product{
	
	private Long barcode;
	private String name;
	private Double price;
	private String type;
	private String discount;
	
	public void setBarcode(Long barcode){
		this.barcode = barcode;
	}
	
	public Long getBarcode(){
		return barcode;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return name;
	}
	
	public void setPrice(Double price){
		this.price = price;
	}
	
	public Double getPrice(){
		return price;
	}
	
	public void setType(String type){
		this.type = type;
	}
	
	public String getType(){
		return type;
	}
	  public void setDiscount(String discount)
     {
	    this.discount=discount;
      }
	  public String getDiscount()
	  {
	  return discount;
	  }
}