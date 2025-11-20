package com.dk.onetomanytomany;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Employee {
	
		@Id
		private int id;
		private String name;
		
		@OneToMany(mappedBy = "employee")
		private List<Laptop> laptops;
		
		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", laptop=" + laptops + "]";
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
		public List<Laptop> getLaptop() {
			return laptops;
		}
		public void setLaptop(List<Laptop> laptop) {
			this.laptops = laptop;
		}
		
		
		}
		

