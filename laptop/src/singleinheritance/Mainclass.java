package singleinheritance;


	class Parent{
		void eat() {
			System.out.println("Parent is eating");
		}
	}
	class Child extends Parent{
		void smile() {
			System.out.println("child a smile");
		}
	}
	public class Mainclass {

	public static void main(String[] args) {
		Child g = new Child();
		g.eat();
		g.smile();
	}

}
