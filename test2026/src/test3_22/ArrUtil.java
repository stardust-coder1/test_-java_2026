package test3_22;

public class ArrUtil {
    //私有化构造方法（禁止创建对象）
    private ArrUtil(){}
    //2.静态方法：求数组最大值
    public static int getMax(int[] arr) {
        int max = arr[0];
        for(int num :arr){
            if(num>max)
                max = num;
        }
        return max;

    }
    //静态方法求数组最小值
    public static int getMin(int[] arr){
        int min = arr[0];
        for(int num:arr){
            if(num<min)
                min = num;
        }
        return min;
    }
}
