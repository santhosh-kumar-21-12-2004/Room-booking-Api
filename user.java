import java.util.*;
import java.util.ArrayList; 
public class user {
	static Details d= new Details();
	 
	public static void main(String[] args) {
		Scanner inp = new Scanner(System.in);
		ArrayList<String>user=new ArrayList<>();
		System.out.println("To Create a User Id Enter : 1");
		System.out.println("If you Already a User : 2");
		int sel=inp.nextInt();
		inp.nextLine();
		For_booking books = new For_booking();
		System.out.println("Enter a User name :");
		 String pp= inp.nextLine();
		if(sel==1)
		{
			
			if(user.contains(pp))
			{
				System.out.println("The user name is already exists !");
			}
			else 
			{
				user.add(pp);
				System.out.println("To Book a room Enter : 1");
				int aa=inp.nextInt();
				if(aa==1)
				{
					books.book(pp);
				}
			}
		}
		else if(sel==2)
		{
			System.out.println("To Book a Room Enter : 1");
			System.out.println("For check details of booking Enter : 2");
		
			int option =inp.nextInt();
			if(option==1)
			{
				books.book(pp);
			}
			else if(option ==2)
			{
				d.detail();
			}
		}
		inp.close();

	}

}
