public class SpiltSubArray {
    public static int spiltArray(int[] nums,int k)
    {
        int l =0, h =0;
        for(int i : nums)
        {
            if(l<i)
            {
                 l = i;
            }
            h = h+i;
        }
        while(l<h)
        {
            int mid  = (l+h)/2;
            if(canSpilt(nums,k,mid))
            {
                h = mid;
            }
            else{
                l = mid+1;
            }
        }
        return l;
    }
    private static boolean canSpilt(int[] nums, int k, int maxSum) {
        int count  =1, currentSum = 0;
        for(int i : nums)
        {
            if(currentSum+i>maxSum)
            {
                count++;
                currentSum = i;
                

            }
            else{
                currentSum +=i;
            }
        }
        return count<=k;
    }
    public static void main(String[] args) {
        int[] arr = {7,2,5,10,8};
        int m = 2;
        System.out.println(spiltArray(arr, m));
    }
    
}
