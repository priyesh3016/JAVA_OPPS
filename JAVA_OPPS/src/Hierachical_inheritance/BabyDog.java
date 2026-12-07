package Hierachical_inheritance;

public class BabyDog extends Animal  {

	void Weep()   {
		System.out.println("Weeping....");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BabyDog b = new BabyDog();
		
		b.eat();
		b.Weep();
	}

}
