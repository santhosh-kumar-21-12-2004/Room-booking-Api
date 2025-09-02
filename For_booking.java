import java.util.HashMap;
import java.util.*;
public class For_booking extends user  {
	public  void book(String user){
		Details d=new Details();
		Scanner inp= new Scanner(System.in);

		HashMap<Integer,String >rooms=new HashMap<>();
		rooms.put(1, "Radison      - Rs.5000//- for (24h)");
		rooms.put(2, "Green ridge  - Rs.4500//- for (24h)");
		rooms.put(3, "Chennys      - Rs.5000//- for (24h)");
		rooms.put(4, "pvs homestay - Rs.3000//- for (24h)");
		rooms.put(5, "grand fusion - Rs.4800//- for (24h)");
		for(Integer key : rooms.keySet()) {
			System.out.println("To Book This Room Enter this number -> "+key+":"+rooms.get(key));
		}
		int val=inp.nextInt();
		if(rooms.containsKey(val))
		{
			d.conform.put(user, rooms.get(val));
			System.out.println("To Show Your Booking Details Enter 1");
			int a=inp.nextInt();
			if(a==1) {
				d.detail();
			}
		}
		else
		{
			System.out.println("Enter a valid number to book the Hotel");
		}
		inp.close();

	}
}