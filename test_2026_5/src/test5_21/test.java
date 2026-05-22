package test5_21;
import java.util.Scanner;
import java.util.Stack;

public class test {
    public static  String enequal(String s){
        Stack<Character>stack = new Stack<>();
        for(int i = 1;i<s.length();i++){
            char c = s.charAt(i);
            if(c!=s.charAt(i-1)||c!=s.charAt(i+1)){
                stack.push(c);

            }
        }

    }
    public static void main(String[] args) {
        //题目 2：删除字符串中的所有相邻重复项
        //题目描述：给出一个由小写字母组成的字符串 s，重复删除相邻的两个相同字符，直到字符串中没有相邻重复项为止。返回最终的字符串。
        //示例：
        //removeDuplicates("abbaca") → "ca"
        //解释：abbaca → aaca → ca
        //removeDuplicates("azxxzy") → "ay"
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

    }
}
