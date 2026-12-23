class rang{
	public static void main(String args[]){
		rang username=new rang();
		username.add(13,24,37,44,59,96);
	}
	void add(int...a){
		int sum=0;
		int i=0;
		for(int b:a){
		sum+=b;
		i++;
	}

	System.out.println(sum);
	System.out.println(i);
}
}