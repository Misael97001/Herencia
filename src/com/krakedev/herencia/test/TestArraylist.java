package com.krakedev.herencia.test;

import java.util.ArrayList;

import com.krakedev.herencia.Hija;

public class TestArraylist {

	public static void main(String[] args) {
		ArrayList<Hija> hijas= new ArrayList<Hija>();
		
		Hija hija1= new Hija(10,3);
		hija1.setDefectos(2);
		hija1.setVirtudes(4);
		hijas.add(hija1);
		
		Hija hija2= new Hija(10,5);
		hija2.setDefectos(6);
		hija2.setVirtudes(1);
		hijas.add(hija2);
		
		
		Hija hija3= new Hija(8,3);
		hija3.setDefectos(6);
		hija3.setVirtudes(1);
		hijas.add(hija3);
		
		System.out.println(hijas);

		
		
	}

}
