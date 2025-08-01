public class BinarySearchCelling {
    public static int binarySearchCelling(int[] arr,int target)
    {
        int low =0,high = arr.length-1,mid;
        while(low<=high)
        {
            mid = low+(high-low)/2;
            if(target==arr[mid])
            {
                return arr[mid];
            }
            else if(target>arr[mid])
            {
                low = mid+1;
            }
            else
            {
                high = mid-1;
            }
        }
        return arr[low];
    }
    public static void main(String[] args) {
        int[] arr = {10,23,89,98,100,178,198};
        int target = 99;
        System.out.println(binarySearchCelling(arr, target));
    }
    
}
