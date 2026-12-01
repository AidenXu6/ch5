
import java.util.Scanner;


public class Triangle {
    public static void main(String[] args) {
		Scanner in= new Scanner (System.in);

    System.out.println("Enter value for a:");
    int a=in.nextInt();
    System.out.println("Enter value for b:");
    int b=in.nextInt();
    System.out.println("Enter value for c:");
    int c=in.nextInt();
    
    if (a<=0){
		System.out.print("Error:a has to be bigger then 0");	
	}else
	
	    if (b<=0){
		System.out.print("Error:b has to be bigger then 0");	
	}else
	
	    if (c<=0){
		System.out.print("Error:c has to be bigger then 0");	
	}
	
	else if (a+b<=c||a+c<=b||b+c<=a){
	System.out.print("Cannot form triangle");		
	}else{
		System.out.print("Can form triangle");	
	}
	

}





}

