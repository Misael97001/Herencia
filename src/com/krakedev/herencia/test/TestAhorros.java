package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		
		Padre padre = new Padre(0,0);
		padre.ahorrar(200);
		System.out.println(padre.getTotalAhorrado());
		
		Hija hija = new Hija (4,3);
		hija.ahorrar(200);
		System.out.println(hija.getTotalAhorrado());
		

		Hijo hijo = new Hijo();
		hijo.ahorrar(200);
		System.out.println(hijo.getTotalAhorrado());

	}

}
