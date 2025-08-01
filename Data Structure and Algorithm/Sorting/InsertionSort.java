package Sorting;
import java.util.Arrays;
public class InsertionSort {
    public static int[] insertionSort(int[] arr)
    {
        int n = arr.length;
        for(int i = 0;i<n-1;i++)
        {
            int curretElement = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>curretElement)
            {
                arr[j+1]= arr[j];
                j--;
            }
            arr[j+1] = curretElement;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr  = {10,23,89,9,12,78};
        System.out.println(Arrays.toString(insertionSort(arr)));
    }
    
}
