package com.neotech.practice;

import java.util.ArrayList;
import java.util.List;

public class ListExample {

	public static void main(String[] args) {
		
		// List tek basina bir interface grubudur o yuzen dogrudan object olusturulamaz
		// xList seklinde interface'i implement etmis bir sinif kullanilir
		
		List<String> list = new ArrayList<>();
		
		list.add("Betul");
		list.add("Max");
		list.add("Asli");
		
		System.out.println(list);
		
		for(String name : list) {
			
			System.out.print(name + " ");
		}
		
		
		
		
		
	}
}
