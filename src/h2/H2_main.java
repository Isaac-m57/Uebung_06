package h2;

public class H2_main 
{
	
	public static void main(String[]args) 
	{
		int[] a = {1,2,3};
		int[] b = {1,2};
		boolean c = compareArrays(a,b);
		System.out.print(c);
	}
	
	//Die folgenden Zeilen sind die Deklaration der in der Aufgabenstellung verlangten Methode.
	
	public static boolean compareArrays(int[] a, int[] b) 
	{
		if(a.length==b.length) 
		{
			int i=0;
			while(i<a.length) 
			{
				if(a[i]!=b[i]) 
				{
					return false;
				}
				else {}
				i++;
			}
			return true;
		}
		else 
		{
			return false;
		}
	}
}
