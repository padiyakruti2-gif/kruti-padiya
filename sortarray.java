import java.util.*; 
class sortarray{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int array[]=new int [10];
		for(int a=0;a<=9;a++){
			array[a]=sc.nextInt();
			//System.out.println(array[a]);
		}
		Arrays.sort(array);
		System.out.println("small number:" +array[0]);
		System.out.println("big number:" +array[9]);

	}
}