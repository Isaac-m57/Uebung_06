package h3;

public class H3_main 
{
	public static void main(String[]args) 
	{
		int[] a = {1,2,1,3,2,4,3,5,4,6,5,7,6,8,7,9,8,0,9,0};
		int[] b = {1,1,2,2,3,3,4,4,5,5,6,6,7,7,8,8,9,9,0,0};
		boolean c = compareArraysVal(a,b);
		System.out.print(c);
	}
	
	//Die folgenden Zeilen sind die Deklaration der in der Aufgabenstellung verlangten Methode.
	
	public static boolean compareArraysVal(int[] a, int[] b) 
	{
		if(a.length==b.length) 
		{
			for(int i=0;i<a.length;i++)
			{
				int x = 0;
				int y = 0;
				for(int j=0;j<a.length;j++) 
				{
					if(a[i]==b[j]) 
					{
						x++;
					}
				}
				for(int k=0;k<a.length;k++) 
				{
					if(a[i]==a[k]) 
					{
						y++;
					}
				}
				if(x != y) 
				{
					return false;
				}
			}
			return true;
		}
		else 
		{
			return false;
		}
	}

}