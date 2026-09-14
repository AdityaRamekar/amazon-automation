package ex_01_Java_Basics;

public class PalindromeInteger32Bit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long num = 121, rev = 0;
		long target = num;
		if(num < 0) {
			System.out.println("No is negative");
		}
		else if(num <= Integer.MAX_VALUE && num >= 0) {
			for(int i = 0;num>0;i++) {
				rev = rev * 10;
				rev = rev + num % 10;
				num /= 10;
				
				System.out.println("num = "+ num + "rev = "+ rev);
				
			}
				if(rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE){
					System.out.println("Not Palindrome" + target);
					
				}else if(rev == target){
					System.out.println("Palindrome = "+rev);
				}else {
					System.out.println("Not palindrome");
				}
		}else {
			System.out.println("No. should 32 bit signed Integer");
		}
		
	}

}
