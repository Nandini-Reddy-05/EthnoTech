//using ArrayList to store student names
import java.util.*;
class studentlist
{
	public static void main(String args[])
	{
		Scanner s = new Scanner(System.in);
		ArrayList<String> arrlist = new ArrayList<>();
		System.out.print("Enter the number of Students:");
		int n = s.nextInt();
		for(int i=0;i<n;i++)
		{
			arrlist.add(s.next());
		}
		System.out.println("Students list:");
		for(String c:arrlist)
		{
			
			System.out.println(c);
		}
	}
}
