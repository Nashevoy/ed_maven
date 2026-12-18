package org.cuatrovientos.examen.dam.clases;

public class ComponentePC {
	String codigoReferencia;
	String modelo;
	String categoria;
	double precioBase;
	int stock;
	boolean reacondicionado;

	public ComponentePC() {
		this.codigoReferencia = "";
		this.modelo = "";
		this.categoria = "PLACA";
		this.precioBase = 0;
		this.stock = 0;
		this.reacondicionado = false;
	}

	public ComponentePC(String codigo, String modelo, String categoria, double precio, int stock,
			boolean reacondicionado) {
		this.codigoReferencia = codigo;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precio;
		this.stock = stock;
		this.reacondicionado = reacondicionado;

	}

	//Garantia calculada segun el tipo de categoria
	public int calcularMesesGarantia() {
		int meses;
		switch (this.categoria) {
		case "CPU":
			meses = 36;
			break;
		case "RAM":
			meses = 60;
			break;
		case "PLACA":
			meses = 24;
			break;
		default:
			meses = 12;
			break;
		}
		//si es reacondicionado se reduce a la mitad
		if (this.reacondicionado) {
			meses = meses / 2;
		}
		return meses;
	}

	public double calcularPrecioFinal() {
		if (this.reacondicionado) {
			double descuento = precioBase * 0.20;
			this.precioBase = this.precioBase - descuento;
		}
		if (this.precioBase < 50) {
			this.precioBase = this.precioBase + 5;
		} else if (this.precioBase < 199.99) {

		} else if (this.precioBase <= 500) {
			double descuento = this.precioBase * 0.02;
			this.precioBase = this.precioBase - descuento;
		} else {
			double descuento = this.precioBase * 0.05;
			this.precioBase = this.precioBase - descuento;
		}
		double iva = this.precioBase * 0.21;
		this.precioBase = this.precioBase + iva;
		return this.precioBase;
	}

	public boolean procesarVenta(int cantidad) {
		if (cantidad <= 0) {
			System.out.print("Error cantidad introducida es 0 o menor ");//si el usuario introduce 0 o menor devuelve Error
			return false;
		} else if (cantidad > this.stock) {
			System.out.print("No hay unidades suficientes stock: " + this.stock + " ");
			return false;
		} else {
			this.stock = this.stock - cantidad;
			double total = this.calcularPrecioFinal() * cantidad;
			System.out.print("Operacion realizada, Coste total: " + total + " \n");
			if(this.stock<3) 
			{
				System.out.print("Stock bajo mínimos \n");
			}
			return true;
		}
	}
	// El Equals lo hice así ya que el que en la presentacion hay dos versiones y no quedo claro cual es la version correcta.
	public boolean equals(Object obj) {
		return this.codigoReferencia.equalsIgnoreCase(((ComponentePC) obj).codigoReferencia);
	}
	
	public String toString() {
		return "ComponentePC\ncodigoReferencia=" + codigoReferencia + "\nmodelo=" + modelo + "\ncategoria=" + categoria
				+ "\nprecioBase=" + precioBase + "\nstock=" + stock + "\nreacondicionado=" + reacondicionado +"\nmeses garantia="+calcularMesesGarantia();
	}
	

}
