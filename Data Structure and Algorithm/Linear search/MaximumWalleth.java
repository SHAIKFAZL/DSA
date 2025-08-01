public class MaximumWalleth {
    public static void maximumWalleth(int[][] arr)
    {
        int maxSum = 0;
        for(int[] i : arr)
        {
            int currentSum = 0;
            for(int j : i)
            {
               currentSum+=j;
            }
            if(currentSum>maxSum)
            {
                maxSum = currentSum;
            }
        }
        System.out.println("The Maximum value for sub array is :"+maxSum);
    }
    public static void main(String[] args) {
        int[][] arr = {{10,12,78},{12,90,78},{10,98,90}};
        maximumWalleth(arr);
    }
    
}
