package Multilevel_inheritance;

public class BabyDog extends Dog  {

	void Weep()   {
		System.out.println("Weeping....");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BabyDog b = new BabyDog();
		b.bark();
		b.eat();
		b.Weep();
	}

}
