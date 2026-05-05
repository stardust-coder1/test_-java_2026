package test5_4;
import java.util.Arrays;
import java.util.Comparator;

public class test5 {
    public static void main(String[] args) {
        Girlfriend g1 = new Girlfriend("xiaoshihsi",18,167);
        Girlfriend g2 = new Girlfriend("xiaoming",21,165);
        Girlfriend g3 = new Girlfriend("xiaozhou",22,169);
        Girlfriend[]arr = {g1,g2,g3};
        //利用arrays中的sorts放啊进行排序
        //匿名内部类 lambda标达式
        Arrays.sort(arr, (o1,o2)-> {
                double temp =o1.getAge()- o2.getAge();
                temp = temp == 0?o1.getHeight()- o2.getHeight():temp;
                temp = temp == 0?o1.getName().compareTo(o2.getName()):temp;
                if(temp>0){
                    return 1;
                }else if(temp<0){
                    return -1;

                }else{
                    return 0;
                }

        });
        //展示数组中的数据
        System.out.println(Arrays.toString(arr));

    }
}
