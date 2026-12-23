using System;
class twodarray{
	static void Main(){
		int [,]arr={{90,78,67},{23,1,45}};
		for(int i=0;i<arr.GetLength(0);i++){
			for(int j=0;j<arr.GetLength(1);j++){
				Console.WriteLine(arr[i,j]);
			}
		}
	}
}