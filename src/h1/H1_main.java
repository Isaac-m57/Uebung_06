package h1;

public class H1_main 
{
	static int [] a = {5,4,3,2,1};
	static int [] b = {1,2,3,4,5};
	public static void main(String[]args) 
	{
		boolean c = isMirrorArray(a,b);
		System.out.print(c);
	}
	
	//Die folgenden Zeilen sind die Deklaration der in der Aufgabenstellung verlangten Methode.
	
	public static boolean isMirrorArray(int[] a,int[] b) 
	{
		if(a.length==b.length) 
		{
			int i=0;
			while(i<a.length-1) 
			{
				if(a[a.length-1-i]!=b[i]) 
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
