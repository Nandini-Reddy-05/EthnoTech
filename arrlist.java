import java.util.*;
class arrlist
{
	public static void main(String args[])
	{
		Scanner s = new Scanner(System.in);
		ArrayList<String> playlist = new ArrayList<>();
		int n = s.nextInt();
		for(int i=0;i<n;i++)
		{
			playlist.add(s.next());
		}
		for(String c:playlist)
		{
			System.out.print(c+" ");
		}
		System.out.println(playlist.size());
		System.out.println(playlist.remove(1));
		System.out.println(playlist.get(0));
	
	}
}