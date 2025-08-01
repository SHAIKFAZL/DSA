class LinearSearch{
    public static boolean linearSearch(int[] arr,int target)
    {
        for(int i : arr)
        {
            if(i == target)
            {
                return true;
            }
        }
        return false;

    }
    public static void main(String[] args) {
        int [] arr = {10,15,78,156,90};
        int target = 78;
        System.out.println(linearSearch(arr, target));
    }
}