package overloading;

public class Meesho {
	public void Length(String name,int price) {
		System.out.println("name :"+name);
		System.out.println("price :"+price);
	}
	public void Length(Long ph_no,String address) {
		System.out.println("ph_no :"+ph_no);
		System.out.println("address :"+address);
	}
	

	public static void main(String[] args) {
		Meesho k = new Meesho();
		k.Length("karuthu",100);
		k.Length(8667290079L, "Kovil street");

	}

}
