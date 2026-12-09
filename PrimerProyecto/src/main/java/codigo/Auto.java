package codigo;

import java.io.Serializable;

public class Auto implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String marca;
	private int anio;
	private boolean electrico;
	
	public Auto() {}
	
	

	public Auto(Integer id, String marca, int anio, boolean electrico) {
		super();
		this.id = id;
		this.marca = marca;
		this.anio = anio;
		this.electrico = electrico;
	}



	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public boolean getElectrico() {
		return electrico;
	}

	public void setElectrico(boolean electrico) {
		this.electrico = electrico;
	}

	@Override
	public String toString() {
		return "auto :" + " id=" + id + ", marca=" + marca + ", anio=" + anio + ", electrico=" + electrico;
	}
	
	

}
