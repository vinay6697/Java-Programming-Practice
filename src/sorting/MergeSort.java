package sorting;

import java.util.Arrays;

public class MergeSort {
	public static void main(String[] args) {
		int[] ar= {15,5,24,8,1,3,16,10,20};
		isMergeSort(ar,0,ar.length-1);
		System.out.println(Arrays.toString(ar));
	}
	
	public static void isMergeSort(int[] ar,int lb,int ub)
	{
		if(lb<ub)
		{
			int mid=(lb+ub)/2;
			isMergeSort(ar,lb,mid);
			isMergeSort(ar,mid+1,ub);
			merge(ar,lb,mid,ub);
		}
	}
	
	public static void merge(int[] ar,int lb,int mid,int ub)
	{
		int[] br=new int[ar.length];
		
		int i=lb;
		int j=mid+1;
		int k=lb;
		
		while(i<=mid && j<=ub)
		{
			if(ar[i]<=ar[j])
			{
				br[k]=ar[i];
				i++;
			}
			else
			{
				br[k]=ar[j];
				j++;
			}
			k++;
		}
		
			while(i<=mid)
			{
				br[k++]=ar[i++];
			}
		
			while(j<=ub)
			{
				br[k++]=ar[j++];
			}
			
			for(int x = lb; x <= ub; x++)
			{
			    ar[x] = br[x];
			}
	}
}
