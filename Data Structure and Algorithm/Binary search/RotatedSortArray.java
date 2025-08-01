public class RotatedSortArray {
    public static void rotatedSortedArray(int[] arr)
    {
        int l = 0,r =arr.length,mid=0;
        while (l<=r) {
            mid  = l+(r-1)/2;
            if(arr[mid]>arr[mid+1]&&arr[mid]>arr[mid-1])
            {
                System.out.println(mid);
                return;
            }
            else if(arr[mid]<arr[l])
            {
                
            }
            
        }
    }
    public static void main(String[] args) {
        
    }
    
}
