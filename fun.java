//function with argument
class fun{
	public static void main(String args[]){
		add(5,18);
		
		add(9,90.90f);
		
	}
	static void add(int a,int b){
		System.out.println("a + b =" +(a+b));
		add(10,30,27);
		
	}
	static void add(int c,int d,int e){
		System.out.println("c + d + e =" +(c+d+e));
	}
	static void add(int a,float b){
		System.out.println("a + b =" +(a+b));
	}
}