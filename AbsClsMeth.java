package index;

abstract class Vehicle{
	abstract void calculateMileage();
	
	void startEngine() {
		System.out.println("Engine Started");
	}
}

class Car extends Vehicle{
	
	void calculateMileage() {
		System.out.println("Car Mileage: 15km/l");
	}
}

class Bike extends Vehicle{
	
	void calculateMileage() {
		System.out.println("Bike Mileage: 40km/l");
	}
}

public class AbsClsMeth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle car = new Car();
		car.startEngine();
		car.calculateMileage();
		
		Vehicle bike = new Bike();
		bike.startEngine();
		bike.calculateMileage();
	}

}
