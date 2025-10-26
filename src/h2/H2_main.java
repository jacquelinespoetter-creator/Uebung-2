package h2;

public class H2_main {
	public static void main(String[] args) {
		
		int i=3, j=15, k=23, min=1, max=45;
		
		if (i<j && i<k) {
		i = min ;
	}

		if (j<i && j<k) {

		j = min ;
		
	}
		
		if (k<i && k<j) {

		k = min ;
		
	}	
	
	if (i>j && i>k) {

	i = max ;
	
}
	
if (j>i && j>k) {

j = max ;

}


if (k>i && k>j) {

k = max ;

}

		 System.out.println("i = " + i);
	        System.out.println("j = " + j);
	        	System.out.println("k = " + k);
	        		System.out.println("min " + min);
	        			System.out.println("max " + max);
}
}