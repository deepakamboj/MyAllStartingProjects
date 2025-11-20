package com.dk.lazyFetch;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class LaptopLazy {
	@Id
	private int Lid;
	private String brand;
	private int ram;

	@Override
	public String toString() {
		return "LaptopLazy [Lid=" + Lid + ", brand=" + brand + ", ram=" + ram + "]";
	}

	public int getLid() {
		return Lid;
	}

	public void setLid(int lid) {
		Lid = lid;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

}
