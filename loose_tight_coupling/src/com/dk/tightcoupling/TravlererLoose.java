package com.dk.tightcoupling;

public class TravlererLoose {

	private Vehicle vehicle;

	TravlererLoose(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public void startJourney() {
		this.vehicle.move();
	}

}
