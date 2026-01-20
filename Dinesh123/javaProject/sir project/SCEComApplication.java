public class SCEComApplication{
	
	public static void main(String args[]){
		SCEcomInputUtil util = new SCEcomInputUtil();
		String storeName = util.readInput();
		SemiCoreStore scStore = new SemiCoreStore(storeName);
		scStore.displayWelcomeMessage();
		String repeat = "Y";
		
		do{
			scStore.displayMenu();
			scStore.collectUserChoiceOfOperation();
			scStore.performOperation();
			repeat = util.collectContinueChoice();
		}while("Y".equals(repeat.toUpperCase()));
		
		System.out.println(storeName + " bye Closing");
		System.out.println("Have a nyc Day ");
		
	}
}