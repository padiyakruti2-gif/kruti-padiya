using System;
class getype{
	static void Main(){
		object text="good";
		object number =123454;
		object long_num=54335.9000;
		Console.WriteLine("type is:"+text.GetType());
		Console.WriteLine("type is:"+number.GetType());
		Console.WriteLine("type is:"+long_num.GetType());
	}
}