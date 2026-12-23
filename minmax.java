import java.util.Scanner;
class minmax{
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("enter first num:");
		int a = sc.nextInt();
		System.out.println("enter second num:");
		int b = sc.nextInt();
		System.out.println("enter third num:");
		int c = sc.nextInt();
		if(a>b && a>c){
			System.out.println("maximum:" +a);
		}
		else if(b>a && b>c){
			System.out.println("maximum:" +b);
		}
		else{
			System.out.println("maximum:" +c);
		}
		if(a<b && a<c){
			System.out.println("minimum:" +a);
		}
		else if(b<a && b<c){
			System.out.println("minimumm:" +b);
		}
		else{
			System.out.println("minimumm:" +c);
		}
		
	}
}