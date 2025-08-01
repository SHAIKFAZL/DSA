class MaximumSubArray{
    public static void maximumSubArray(int[] arr)
    {
        int currentSum = arr[0];
        int maxSum = arr[0];
        int start = 0;
        int subStrat = 0;
        int subEnd = 0;
        for(int i =1;i<arr.length;i++)
        {
            if(currentSum+arr[i]>arr[i])
            {
                currentSum = currentSum+arr[i];
            }
            else{
                currentSum = arr[i];
                start = i;
            }
            if(maxSum<currentSum)
            {
                maxSum = currentSum;
                subStrat = start;
                subEnd = i;
            }
        }
        System.out.println("Maximum sub array :"+subStrat+" to "+subEnd);
        for(int i = subStrat;i<=subEnd;i++)
        {
            System.out.print(arr[i]+" ");
        }

        System.out.println("\nthe maximum sum is :"+maxSum);
    }
    public static void main(String[] args) {
        int[] arr = {10,34,10,99,56,67,12};
        maximumSubArray(arr);
    }
}