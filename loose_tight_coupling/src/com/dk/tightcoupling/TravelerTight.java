package com.dk.tightcoupling;

public class TravelerTight {
	
	Car car;
	Cycle cycle;
	Bike bike;
	
	TravelerTight(){
		this.bike = new Bike();
	}
	
	void startJourney() {
		this.bike.move();
		
	}

}
