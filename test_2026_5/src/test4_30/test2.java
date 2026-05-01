package test4_30;

// 学生类定义（静态内部类）
class Student {
    String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class test2 {
    public static void main(String[] args) {
        // 输入学生数组
        Student[] students = {
                new Student("小明", 85),
                new Student("小红", 92),
                new Student("小刚", 78),
                new Student("小丽", 95)
        };

        // 优化版冒泡排序：按成绩降序
        for (int i = 0; i < students.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < students.length - 1 - i; j++) {
                // 降序：前一个分数 < 后一个，就交换
                if (students[j].score < students[j + 1].score) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // 已经有序，提前退出
            }
        }

        // 按要求格式输出
        for (int i = 0; i < students.length; i++) {
            System.out.print(students[i].name + "(" + students[i].score + ")");
            if (i != students.length - 1) {
                System.out.print(", ");
            }
        }
    }
}