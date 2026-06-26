package day1;

public class Program3_DatatypeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //boolean takes 1 bit
		boolean result = false;
		System.out.println(result);
		
		
		//bytes takes 1 byte = 8 bits
		//-128 to 127\
		byte ans = -128;
		System.out.println(ans);
		
		
		//short takes takes 2 bytes
		//-32000 to 32000
		short data = -32000;
		System.out.println(data);
		
		
		//char takes 2 bytes
		char alpha = 'A';
		System.out.println(alpha);
		
		// long 8 bytes
		long phoneNumber=9876543210L;
		System.out.println(phoneNumber);
		
		//4 bytes 7 floating pts
		float marks1=98.12345678f;
		System.out.println(marks1);
		
		float marks2=987.123456789f;
		System.out.println(marks2);
		
		
		//8 bytes 15 floating pts
		double data3 = 1234.123456789012345;
		System.out.println(data3);
		
		double data4 = 999.123456789012345;
		System.out.println(data4);
	}

}
