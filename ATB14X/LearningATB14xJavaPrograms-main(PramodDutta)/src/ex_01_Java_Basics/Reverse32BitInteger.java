package ex_01_Java_Basics;

public class Reverse32BitInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long num = Integer.MAX_VALUE,rev = 0;
		
//		System.out.println(Byte.SIZE);
//		System.out.println(Byte.MAX_VALUE);
//		System.out.println(Short.SIZE);
//		System.out.println(Short.MAX_VALUE);
//		System.out.println(Integer.SIZE);
//		System.out.println(Integer.MAX_VALUE);
//		System.out.println(Integer.BYTES);
//		System.out.println(Integer.valueOf(num));
//		System.out.println(Integer.bitCount(num));
//		System.out.println(Long.SIZE);
//		System.out.println(Long.MAX_VALUE);
		
		if(num <= Integer.MAX_VALUE && num > 0) {
			for(int i = 0;num>0;i++) {
				rev = rev *= 10;
				rev = rev + num % 10;
				num /= 10;
				
				System.out.println("num = "+ num + "rev = "+ rev);
				
			}
		if(rev >= Integer.MAX_VALUE){
			System.out.println("0");
			
		}else {
			System.out.println("rev = "+rev);
		}
		}else {
			System.out.println("No. should 32 bit signed Integer");
		}
		
		
		
//		if(sizeOf(num) >= Integer.SIZE) {
//	}

}
	
}
