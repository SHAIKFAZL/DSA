public class ElementIn2D {
    public static void search(int[][] arr,int target)
    {
        int row = 0;
           for(int[] i :arr)
           {
            row++;
            int col =0;
            for(int j :i)
            {
                col++;
               if(j==target)
               {
                     System.out.println("Element found at "+row+" "+col);
                     return;
               }
            }
             
           }
          System.out.println("Element not found");

        
    }
    public static int max(int[][] arr)
    {
        int max = Integer.MIN_VALUE;
        for(int[] i : arr)
        {
            for(int j : i)
            {
                if(j>max)
                {
                    max = j;
                }
            }
        }
        
        return max;
    }
    public static void main(String[] args) {
        int[][] arr = {{10,23,90},{12,90,187},{198,786,675}};
        int target = 786;
        search(arr, target);
        System.out.println("The maximum element is :"+max(arr));

    }
    
}
