package datatypes;

public class datatype {

	/*
	 * -------------Data type -------------
	 * 1. Primitive:
	 * a. byte
	 * b. short
	 * c. int
	 * d. long 
	 * e. float
	 * f. double
	 * g. boolean
	 * 
	 * 2. Non primitive:
	 * 
	 * a. String
	 * b. Classes 
	 * c. Array
	 * d. Collection 
	 * e. Date 
	 * f. Enum
	 * 
	 * 
	 */
	public static void main(String[] args) {
		System.out.println("Size of byte "+Byte.SIZE+"mine value"+Byte.MIN_VALUE+"max value"+Byte.MAX_VALUE);
		
		int a = 6767;
		Integer k = a;  //auto boxing .We can use k.  to find different methods 
		
		Double p = 43434.4343;
		double r = p;  //auto unboxing. We can use p. to find different methods 
		
		System.out.println(Integer.toBinaryString(9000));
		System.out.println(Integer.toHexString(9000));
		System.out.println(Integer.toOctalString(9000));
		
	}
}
