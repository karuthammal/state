package polymorphism;

public class Amazonprime {
	public void Search(String email,Long ph_no) {
		System.out.println("email :"+email);
		System.out.println("ph_no :"+ph_no);
	}

	public static void main(String[] args) {
		Amazonprime h = new Amazonprime();
		h.Search("karuthammal1234",86672900879L);
		
		Amazon j = new Amazon();
		j.Search("karuthammal",199);
		
		
	}

}
