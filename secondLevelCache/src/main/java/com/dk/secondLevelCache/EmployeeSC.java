package com.dk.secondLevelCache;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class EmployeeSC {
	@Id
	private int id;
	private String name;
	@OneToMany
	private List<LaptopSC> laptops;
	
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
	public List<LaptopSC> getLaptopSC() {
		return laptops;
	}
	public void setLaptopSC(List<LaptopSC> laptops) {
		this.laptops = laptops;
	}
	

}