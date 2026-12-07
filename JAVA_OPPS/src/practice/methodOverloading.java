package practice;

public class methodOverloading {
	


	int add(int a, int b) {
		
		
        return a + b;
    }
		
	
	int add( int a,int b,int c) {
		
		return a + b + c ;
		
	}
		
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		methodOverloading obj = new methodOverloading();
		System.out.println(obj.add(33, 44, 55));
		
	}

}
