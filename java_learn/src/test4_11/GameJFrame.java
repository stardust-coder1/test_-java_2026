package puzzle_game.UI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    //JFrame 界面，窗体
    //规定：GameJFrame这个界面表示的就是游戏的主界面
    //跟游戏相关的所有界面就写在这个类中
    int[][] data = new int[4][4];

    //记录空白方块在二维数组中的位置
    int x = 0;
    int y = 0;

    //定义一个二维数组，存储正确的数据
    int[][] win = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0},
    };
    //定义一个变量，记录当前展示图片的路径
    String path = "D:\\Java项目\\Java-puzzle-game\\java-puzzle-game\\java_puzzle_game\\src\\puzzle_game\\UI\\image\\animal\\animal3\\";
    //定义变量用来统计步数
    int step = 0;
    
    // ✅ 菜单项要定义成成员变量！这样 actionPerformed 才能访问到
    JMenuItem replayItem;
    JMenuItem reLoginItem;
    JMenuItem closeItem;
    JMenuItem accountItem;
    
    public GameJFrame() {

        initFrame();
        //初始化菜单
        initJMenuBar();

        //打乱版初始化数据
        initdata();

        //初始化图片
        initImage();

        //显示界面
        this.setVisible(true);

    }

    //初始化数据（打乱版）
    public void initdata() {
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};

        // 打乱
        Random r = new Random();
        for (int i = 0; i < tempArr.length; i++) {
            int index = r.nextInt(tempArr.length);
            int temp = tempArr[i];
            tempArr[i] = tempArr[index];
            tempArr[index] = temp;
        }

        // 一维数组转二维数组（就这一个循环！）
        for (int i = 0; i < tempArr.length; i++) {
            if (tempArr[i] == 0) {
                x = i / 4;
                y = i % 4;
            } else {
                data[i / 4][i % 4] = tempArr[i];
            }
        }
    }


    //初始化图片
    private void initImage() {

        //清空原本已经出现的所有图片
        this.getContentPane().removeAll();

        if(victory()){
            //显示胜利的图标
            JLabel winJLabel = new JLabel(new ImageIcon("D:\\Java项目\\Java-puzzle-game\\java-puzzle-game\\java_puzzle_game\\src\\puzzle_game\\UI\\image\\animal\\win.png"));
            winJLabel.setBounds(203,283,197,73);
            this.getContentPane().add(winJLabel);
        }

        JLabel stepCount = new JLabel("步数"+step);
        stepCount.setBounds(50,30,197,73);
        this.getContentPane().add(stepCount);

        //外循环---
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                //获取图片的序号
                int number = data[i][j];
                //创建JLabel的对象（管理容器）
                JLabel jLabel = new JLabel(new ImageIcon(path + number + ".jpg"));
                //指定图片位置
                jLabel.setBounds(105 * j + 83, 105 * i + 134, 105, 105);
                //给图片添加边框
                jLabel.setBorder(new BevelBorder(1));

                //把管理器添加到页面中
                this.getContentPane().add(jLabel);

            }
        }
        //先加载的图片在上方，后加载的图片在下方
        //添加背景图片
        JLabel background = new JLabel(new ImageIcon("D:\\Java项目\\Java-puzzle-game\\java-puzzle-game\\java_puzzle_game\\src\\puzzle_game\\UI\\image\\animal\\background.png"));
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);

        //刷新界面
        this.getContentPane().repaint();


    }

    private void initJMenuBar() {
        //初始化菜单
        //创建的整个菜单对象
        JMenuBar jMenuBar = new JMenuBar();
        //创建菜单上的两个选项的对象（功能  关于我们）

        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        //创建选项下面的条目对象
        replayItem = new JMenuItem("重新游戏");
        reLoginItem = new JMenuItem("重新登录");
        closeItem = new JMenuItem("关闭游戏");
        accountItem = new JMenuItem("公众号");

        //将每一个选项下面的条目添加到选项中
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);

        aboutJMenu.add(accountItem);
        //给条目绑定事件
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);

        //将菜单里面的两个选项添加到菜单中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initFrame() {
        //设置界面的宽高
        this.setSize(608, 680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //取消默认的居中放置，只有取消，才会按照xy轴的形式添加组件
        this.setLayout(null);
        //给整个界面添加键盘监听事件
        this.addKeyListener(this);


    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    //按下不松调用这个方法
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65) {
            //把界面中的所有图片全部删除
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(path + "all.jpg"));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            //加载背景图片
            //添加背景图片
            JLabel background = new JLabel(new ImageIcon("D:\\Java项目\\Java-puzzle-game\\java-puzzle-game\\java_puzzle_game\\src\\puzzle_game\\UI\\image\\animal\\background.png"));
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);
            //刷新界面
            this.getContentPane().repaint();

        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        //判断游戏是否胜利，如果胜利，则方法直接结束，不能在执行移动下面的代码
        if (victory()){
            //结束方法
            return;
        }


        //对上下左右进行判断
        //左 37 上 38 右 39 下 40
        int code = e.getKeyCode();
        //System.out.println(code);
        if (code == 37) {
            System.out.println("向左移动");
            if (y >= 0 && y <= 3) {
                //逻辑：
                //x y 表示空白块
                //把空白块右方的数字赋值给空白方块
                data[x][y] = data[x][y + 1];
                data[x][y + 1] = 0;
                y++;
                step++;
                initImage();
            }

        } else if (code == 38) {
            System.out.println("向上移动");
            if (x >= 0 && x <= 3) {
                //把空白方块下方的数字往上移动
                //x y 表示空白方块
                //把空白方块下方的数字赋值给空白方块
                data[x][y] = data[x + 1][y];
                data[x + 1][y] = 0;
                x++;
                step++;
                // 调用方法按照最新的数字加载图片
                initImage();
            }
        } else if (code == 39) {
            System.out.println("向右移动");
            if (y >= 0 && y <= 3) {
                //把空白方块左边的数字赋值给空白方块
                data[x][y] = data[x][y - 1];
                data[x][y - 1] = 0;
                y--;
                step++;
                initImage();
            }
        } else if (code == 40) {
            System.out.println("向下移动");
            if (x >= 0 && x <= 3) {
                data[x][y] = data[x - 1][y];
                data[x - 1][y] = 0;
                x--;
                step++;
                initImage();
            }
        } else if (code == 65) {
            initImage();
        }
        //w一键通关
        else if (code == 87) {
            data = new int[][]{
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0}
            };
            initImage();
        }
        //判断data数组中的数据是否跟win数组中相同
        // 如果全部相同，返回true，反之返回false
    }
    public boolean victory() {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] != win[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //获取当前被点击的条目对象
        Object obj = e.getSource();
        //判断
        if(obj == replayItem){
            System.out.println("重新游戏");
            //计步器清零
            step =0;
            //再次打乱二维数组中的数据
            initdata();
            //重新加载图片
            initImage();
        }else if(obj == reLoginItem){
            System.out.println("重新登录");
        }else if(obj == closeItem){
            System.out.println("关闭游戏");
        }else if(obj == accountItem){
            System.out.println("公众号");
        }
    }
}



