public class FirstandLastPosition {
    static int firstOcc(int[] arr, int target)
    {

        int i = 0, n= arr.length-1,result =-1;
        while (i<=n) {
            int mid = i+(n-i)/2;
            if(target == arr[mid])
            {
                result = mid;
                n = mid-1;

            }
            else if(target>arr[mid])
            {
                i = mid+1;
            }
            else
            {
                n = mid-1;
            }
            

            
        }
        return result;
    }
    static int lastOcc(int[] arr, int target)
    {

        int i = 0, n= arr.length-1,result =-1;
        while (i<=n) {
            int mid = i+(n-i)/2;
            if(target == arr[mid])
            {
                result = mid;
                i = mid+1;

            }
            else if(target>arr[mid])
            {
                i = mid+1;
            }
            else
            {
                n = mid-1;
            }
            

            
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,4,4,4,9,10,98};
        int target = 9;
        System.out.println("["+firstOcc(arr, target)+","+lastOcc(arr, target)+"]");
     }
    
}
