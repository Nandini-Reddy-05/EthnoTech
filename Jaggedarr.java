import java.util.*;
class Jaggedarr
{
	public static void main(String args[])
	{
		Scanner s = new Scanner(System.in);
		int[][] jag = new int[3][];
		jag[0]= new int[1];
		jag[1]=new int[2];
		jag[2]=new int[3];
		for(int i=0;i<jag.length;i++)
		{
			for(int j=0;j<jag[i].length;j++)
			{
				jag[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<jag.length;i++)
		{
			for(int j=0;j<jag[i].length;j++)
			{
				System.out.print(jag[i][j]+" ");
			}
			System.out.println();
		}
	}
}
		