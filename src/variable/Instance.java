package variable;

public class Instance {
	int a =677;  // instance
	int c =87;
	public void instance1() {
		System.out.println("enter the vakue of the instance"+a);
		
		
	}
	public void local() {
		int c = 9876;///local variable 
		System.out.println("eter the vakue of the local variable "+c);
		System.out.println("eter the vakue of the local variable "+this.c);
		
	}
	
	public void name2() {
		a=8765;///instance overide 
		System.out.println("ythe override value "+a);
		
	}
	public static void main(String[] args) {
		Instance a= new Instance();
		a.local();
		a.instance1();
		a.name2();
		System.out.println(a.a);
	}

}
