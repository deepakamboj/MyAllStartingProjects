package com.dk.lazyFetch;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class EmpLazy {
	@Id
	private int id;
	private String name;
	@OneToMany
	private List<LaptopLazy> laptops;
	
	@Override
	public String toString() {
		return "EmpLazy [id=" + id + ", name=" + name + ", laptops=" + laptops + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<LaptopLazy> getLaptopLazy() {
		return laptops;
	}
	public void setLaptopLazy(List<LaptopLazy> laptops) {
		this.laptops = laptops;
	}
	

}
