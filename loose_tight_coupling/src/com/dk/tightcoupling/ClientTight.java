package com.dk.tightcoupling;

public class ClientTight {

	public static void main(String[] args) {
		
		Vehicle vehicle = new Car();//for loose coupling change reference of bike,cycle etc classes here
		
		TravlererLoose tt = new TravlererLoose(vehicle);
		tt.startJourney();
	}

}
