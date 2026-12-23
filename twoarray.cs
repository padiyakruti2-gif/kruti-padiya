using System;
class twoarray{
	static void Main(){
		int[,] arr={{90,80,70},{80.78,67}};
		for(int i=0;i<arr.GetLength(0);i++){
				for(int j=0;j<arr.GetLength(1);j++){
					Console.WriteLine(arr[i,j]);
					}
						Console.WriteLine(" ");		
		}
	}
}