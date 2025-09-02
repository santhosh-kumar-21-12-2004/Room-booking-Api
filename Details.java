import java.util.*;
public class Details extends user {
	HashMap<String , String >conform = new HashMap<>();
	public void detail() {
		Scanner inp= new Scanner(System.in);
		System.out.println("Enter a username");
		String dd=inp.nextLine();
		if(conform.containsKey(dd))
		{
			System.out.println(dd+" "+conform.get(dd)+"\nyour room will be booked");
		}
		inp.close();
	}

}
