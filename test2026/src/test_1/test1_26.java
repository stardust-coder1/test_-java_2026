package test_1;

public class test1_26 {
    public static int binarySearch( int [] args , int a){
        int left = 0;
        int right = args.length -1;
        while(left<right)
        {
            int mid = (left+right)/2;
            if(args[mid] == a)
            {
                return mid;
            }
            else if(args[mid]>a)
            {
                return left = mid+1;
            }
            else {
                return right = mid-1;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int target = 5;
        int result = binarySearch(arr,target);
        if( result != -1){
            System.out.println("目标值是"+target+"索引值是"+result);
        }
        else{
            System.out.println("目标值不存在！");
        }
    }
}
