package test3_22;

public class Test {
    public static void main(String[] args) {
        int [] arr={10,20,30,40};
        //直接通过工具类调用方法
        System.out.println("最大值为："+ArrUtil.getMax(arr));
        System.out.println("最小值为："+ArrUtil.getMin(arr));
    }
}
