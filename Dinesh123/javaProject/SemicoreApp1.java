public class SemicoreApp1 // calling class its has maximum method callings
{
public static void main(String[]args)
{
	SemicoreInputUtil1 util1=new SemicoreInputUtil1();
	util1.enterMsz();
	String storename = util1.readInput();
    SemicoreStore1 scStore=new SemicoreStore1(storename);
	scStore.displayWelcomeMessage();
	
	
   do{	
	scStore.displayMenu();
	scStore.collectUserChoiceOfOperation();
	scStore.performOperation();
	;
     }
	while ("Y".equalsIgnoreCase(util1.CollectionContinueChoice()));
	 System.out.println(storename+"   bye closing  ");

}
}