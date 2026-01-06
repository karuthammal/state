package polymorphism;

public class Amazon {
	public void Search(String name,int price) {
		System.out.println("name :"+name);
		System.out.println("price :"+price);
	}
	

	public static void main(String[] args) {
		Amazon j = new Amazon();
		j.Search("karuthammal",199);
		
	}

}
