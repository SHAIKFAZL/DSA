class BinarySearchOS{
    public static void AorD(int[] arr, int target)
    {
        int low  =0, high = arr.length-1;
        boolean isAcsend = arr[0]<arr[high];
        int mid;
        while(low<=high)
        {
            mid = low+((high-low)/2);
            if(isAcsend)
            {
                if(target == arr[mid])
                {
                    System.out.println(target+" is found at "+mid);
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
            else{
                if(target==arr[mid])
                {
                    System.out.println(target+" is found at "+mid);
                    return;
                }
                else if(target<arr[mid]){
                    low = mid+1;

                }
                else
                {
                    high = mid-1;
                }
            }
        }
        System.out.println(target+" is not found");

    }
    public static void main(String[] args) {
        int[] arr = {10,12,36,78,90,177};
        int target = 90;
        AorD(arr, target);
        int[] arr1 = {90,87,67,54,34,12};
        int target1 = 67;
        AorD(arr1, target1);
    }
}