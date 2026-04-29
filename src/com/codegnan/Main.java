package com.codegnan;

public class Main {
	public static void main(String[]args) {
		int n=10;
		String bn = "";
		String res = "";
		
		while (n!=0) {
			
		int rem=n%2;
		bn = rem+bn;
		n/=2;
		}
		
		for(int i=0;i<bn.length();i++) {
			if(bn.charAt(i)=='0') {
				res=res+"1";
			}else {
				res = res+"0";
			}
		}
		System.out.println(res);
	}
	

}
