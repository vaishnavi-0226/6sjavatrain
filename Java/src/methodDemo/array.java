package methodDemo;

import java.util.Arrays;

public class array {
	public static void demo(int ar[])
	{
		int count=0;
		int temp=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]%2==0)
			{
				temp++;
			}
			int array[]=new int[temp];
			for(int j=0;j<ar.length;j++)
			{
				if(ar[j]%2==0)
				{
					
					array[count]=ar[i];
					count++;
				
				}
			}
			System.out.println(Arrays.toString(array));
	}
	}

	public static void main(String[] args) {
		int ar[]= {12,24,123,61,54};
		demo(ar);
	
	}

}
