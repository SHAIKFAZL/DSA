public class BinarySearch{
    public static void binarySearch(int[] arr, int target){
        int low  = 0,high = arr.length-1;
        int mid;
        while(low<=high)
        {
            mid = low+((high-low)/2);
            if(target==arr[mid])
            {
                System.out.println(target +"is at found at "+mid);
                return;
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
        System.out.println(target+" is not found");

    }
    public static void main(String[] args) {
        int[] arr = {1,5,7,8,19,78,100};
        int target = 19;
        binarySearch(arr, target);
    }

    
}
