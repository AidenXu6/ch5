
import java.util.Scanner;


public class Quadratic {
    public static void main(String[] args) {
		Scanner in= new Scanner (System.in);

    System.out.println("Enter value for a:");
    int a=in.nextInt();
    System.out.println("Enter value for b:");
    int b=in.nextInt();
    System.out.println("Enter value for c:");
    int c=in.nextInt();
    
    if (a==0){
		System.out.print("Error:cannot divide by 0");	
	}
	
	else if (Math.pow(b,2)-4*a*c<0){
		System.out.print("Error:Caannot have negative sqaure root");	
	}else{
	
double x1 = (-b + Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
double x2 = (-b - Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);

	System.out.print("x1= "+x1+"x2= "+x2);
}
}





}

