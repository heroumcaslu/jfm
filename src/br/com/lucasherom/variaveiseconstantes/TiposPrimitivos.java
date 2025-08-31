package br.com.lucasherom.variaveiseconstantes;

public class TiposPrimitivos {

	public static void main(String[] args) {
		byte bbyte = 127;
		short sshort = 32767;
		int  iint  = 125;
		long llong = 125L;
		float ffloat = 23.14F;
		double ddouble = 23.14;
		boolean boo = false;
		char cchar = 'A';
		char ccharr = 65;
		char ccharrr = '\u0041';
		
		System.out.println(cchar);
		System.out.println(ccharr);
		System.out.println(ccharrr);
		
		byte valorByte = 1;
		
		int valorInt = valorByte;
		
		valorByte = (byte) valorInt;
		
		
		float valorFloat = (float) 3.14;
		
		
		int valorIntFloat = (int) valorFloat;
		
		System.out.println(valorIntFloat);
		
		// byte short char int long float double
		
		double pi = 3.14;
		byte bytePi = (byte) pi;
		
		System.out.println(bytePi);
		
	}

}
