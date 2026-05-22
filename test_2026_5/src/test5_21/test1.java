package test5_21;
import java.util.Stack;
import java.util.Scanner;
public class test1 {


        // 判断是否有效括号
        public static boolean isValid(String s) {
            Stack<Character> stack = new Stack<>();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                // 左括号入栈
                if(c == '(' || c == '{' || c == '['){
                    stack.push(c);
                }else{
                    // 右括号
                    if(stack.isEmpty()){
                        return false;
                    }
                    char top = stack.pop();
                    if(c == ')' && top != '(') return false;
                    if(c == '}' && top != '{') return false;
                    if(c == ']' && top != '[') return false;
                }
            }
            return stack.isEmpty();
        }

        // 主方法：手动输入字符串
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("请输入括号字符串：");
            String str = sc.next(); // 手动输入

            boolean res = isValid(str);
            if(res){
                System.out.println("合法有效");
            }else{
                System.out.println("不合法无效");
            }
        }
    }

