class range{
	public static void main(String args[]){
		range username=new range();
		username.add(5,4,2,200,1213,1122);
	}
	void add(int ...a){
		int sum=0;
		int i=0;
		int s;
		for(int b:a){
			sum+=b;
			i++;
		}
		
		System.out.println(sum);
		System.out.println(i);
		if(b>100){
			s+=b;
			System.out.println(s);
		}
	}
}