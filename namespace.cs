namespace Myfirstnamespace{
	using myfourth;	
	myfourth.four obj4= new myfourth.four();
			obj4.display();
	class one{
		public void get(){
			System.Console.WriteLine("get method");
		}
	}
}
namespace Mysecondnamespace{
	class two{   
		public void show(){
			System.Console.WriteLine("hello");
		}
	}
}
namespace myfourth{
	class four{
		public void display(){
			System.Console.WriteLine("my fourth namespace");
		}
	}
}
namespace Mythirdnamespace{
	using Myfirstnamespace;
	using Mysecondnamespace;
	class third{
		static void Main(){
			Myfirstnamespace.one obj=new Myfirstnamespace.one();
			obj.get();
			Mysecondnamespace.two obj1=new Mysecondnamespace.two();
			obj1.show();
				
		}
	}
}
