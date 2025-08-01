public class NumberOfEven {
    public static boolean even(int n)
    {
        return n%2==0;
    }
    public static int length(int n) {
        if (n == 0) return 1;
        return (int)(Math.log10(n)) + 1;
    }
    public static void main(String[] args) {
        int[] arr = {10,15,780,65};
        int count = 0;
        for(int i : arr)
        {
            System.out.println("the length of the "+i+" is "+length(i));
            if(even(i))
            {
                
                count++;
            }
        }
        System.out.println("the total number of even number :"+count);
    }
    
}
