package abstraction;
abstract class Vehicle {
	abstract void drive();
	{
		System.out.println("THis is driving");
	}
	static class Bus extends Vehicle{
		void drive() {
			System.out.println("This is bus drive");
		}
	}
	static class Car extends Vehicle{
		void drive() {
			System.out.println("car drive");
		}
	}

	public static void main(String[] args) {
		Vehicle k = new Bus();
		Vehicle l = new Car();
		k.drive();
		l.drive();

	}

}
