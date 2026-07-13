package java_tokens;

public class Type_Conversion {

	public static void main(String[] args)
	{
		//implicit type conversion (Automatic conversion from smaller to larger
		//byte-->short-->char-->int-->long-->float-->double
		/*byte a=10;
		short b=a;
		System.out.println("short value: "+a);
		
		int c=100;
		float d=c;
		System.out.println("float value: "+d);
		char ch ='b';
		int num=ch;
		
		System.out.println("char value:" +ch);
		System.out.println("int value (ASCII):"+num);*/
		
		//Explicit Type conversion (Manual conversion)
		
		//float f= 99.99f;
		//int i=(int)f;
		
		//System.out.println("float value:"+f);
		//System.out.println("int value:"+i);
		
		double d=33.0;
		char ch=(char)d;
		System.out.println("double value:"+d);
		System.out.println("char value (ASCII):"+ch);	
	

	}

}
