package h3;

public class H3_main {
	public static void main(String[] args) {
		int i = 10, j= 5, k= 300;
		
		boolean a = i>j;
		boolean b = i>200;
		boolean c = j>100;
		
		if (a== true && b== false && c== false) {
			
			k = 1;
		}
		
			else if (a== true && b== true && c== false) {
			
				k = 2;
		}
		
				else if (a== true && b== true && c== true) {
			
					k = 3;
		}
		
					else if (a== false && b== false && c== false) {
			
							k = 4;
		}
		
						else k = -10;
					
					
		 System.out.println("i = " + i);
	        System.out.println("j = " + j);
	        	System.out.println("k = " + k);
}
}