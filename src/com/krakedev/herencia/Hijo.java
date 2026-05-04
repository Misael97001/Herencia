package com.krakedev.herencia;

public class Hijo extends Padre{
	
	private int juguetes;
	
	public Hijo() {
		
	}

	public Hijo(int virtudes, int defectos, int juguetes) {
		super();
		setDefectos(defectos);
		setVirtudes(virtudes);
		this.juguetes = juguetes;
	}

	@Override
	public String toString() {
		return "Hijo [juguetes=" + juguetes + ", getDefectos()=" + getDefectos() + ", getVirtudes()=" + getVirtudes()
				+ "]";
	}

	@Override
	public void ahorrar(double monto) {
		double ahorrado= getTotalAhorrado()+monto;
		 setTotalAhorrado(ahorrado*0.5);
	}

}
