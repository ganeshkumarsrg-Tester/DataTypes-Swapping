package javaprograms;

public class Swapping {
public static void swapping_Example() {
		
		//Before swapping Condition
		int temp;
		int a=10;
		int b=20;
		
		System.out.println("Before Swapping");
		System.out.println(+a);
	    System.out.println(+b);
	   
		// Swapping Condition
		temp=a;
		a= b;
		b=temp;
		System.out.println("After Swapping");
		System.out.println(+a);
	    System.out.println(+b);
	}


	public static void main(String[] args) {
		Swapping Obj= new Swapping();
		Obj.swapping_Example();
		
	}

}
