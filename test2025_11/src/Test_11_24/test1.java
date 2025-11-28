package Test_11_24;

public class test1 {
    public static void transform(int[] arr) {
        for(int i = 0;i<arr.length;i++)
        {
            arr[i]=arr[i]*2;
        }
    }

    public static void main(String[] args) {
        int[] array={2,5,6,9};
        transform(array);
        for(int i = 0;i<array.length;i++)
        {
            System.out.println(array[i]);
        }
    }
}
