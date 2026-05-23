package test5_23;
import java.util.HashMap;
import java.util.Map;

public class test1 {
    //## 练习题 2：HashMap 统计单词出现次数
    //题目 ：统计一句话中每个单词出现的次数
    //String str = "hello java hello world java java";
    //
    // 预期结果:
    // hello 出现了 2 次
    // java 出现了 3 次
    // world 出现了 1 次
    public static void main(String[] args) {
        String str = "hello java hello world java java";
        HashMap<String, Integer> map = new HashMap<>();
        // 按空格拆分单词
        String[] words = str.split(" ");

        for (String word : words) {
            // 单词不存在默认0，存在则取值，次数+1
            int count = map.getOrDefault(word, 0);
            map.put(word, count + 1);
        }

        // 遍历输出结果
        for (Map.Entry<String,Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "：" + entry.getValue() + "次");
        }


    }
}
