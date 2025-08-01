public class PeakElementInArray {
    public static void peakElement(int[] arr)
    {
        int l = 0,r = arr.length-1,mid;
        while (l<r) {
            mid = l+(r-l)/2;
            
            if(arr[mid]<arr[mid+1])
            {
                l = mid+1;
            }
            else if(arr[mid]>arr[mid+1])
            {
                r = mid;
            }
            
            
        }
        System.out.println("the peak element is :"+arr[l]);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,3,2,1};
        peakElement(arr);
    }
}
