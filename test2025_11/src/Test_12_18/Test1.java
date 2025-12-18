package Test_12_18;

public class Test1 {
    public static int binarySearch(int[] array,int key){
        int left = 0;
        int right = array.length-1;
        while(left<=right){
            int mid = (left+right)/2;
            if (array[mid]==key){
                return mid;
            }else if(array[mid] >key){
                right = mid-1;
            }else{
                left = mid +1;

            }
        }return -1;
    }

    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        int index = binarySearch(array,3);
        System.out.println(index);

    }
}
