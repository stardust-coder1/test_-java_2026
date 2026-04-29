package test4_28;

public class test1 {
    public static void main(String[] args) {
        //分块查找核心思想
        //块内无须，块间有序
        int []arr = {16,5,9,12,21,18,
                     32,23,37,26,45,34,
                     50,48,61,52,73,66};
        //创建三个块的对象
        Block b1 = new Block(21,0,5);
        Block b2 = new Block(45,6,11);
        Block b3 = new Block(73,12,17);

        //定义数组用来管理三个块的对象（索引表）
        Block[] blockArr = {b1,b2,b3};
        //定义一个变量记录要查找的值
        int number = 23;
        int index = getIndex(blockArr,arr,number);
        System.out.println(index);

    }
    //利用分块查找的原理，查询number的索引
    private static int getIndex(Block[]blockArr,int[]arr,int number){
        //1.确定number是哪一块
        int indexBlock = findIndexBlock(blockArr,number);
        if (indexBlock == -1){
            //表示number不在数组中
            return -1;
        }
        //2.获取这一块的起始索引和结束索引
        int startIndex = blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();
        for (int i = startIndex; i < endIndex; i++) {
            if(arr[i] == number){
                return i;
            }
        }
        return -1;
    }
    //定义一个方法，用来确定number在哪一块
    public static int findIndexBlock(Block[]blockArr,int number){
        //从0索引开始，遍历blockArr,如果number小于max，表示number不在这一块中
        for (int i = 0; i < blockArr.length; i++) {
            if(number<=blockArr[i].getMax()){
                return i;
            }
        }
        return -1;
    }
}
class Block{
    private int max;//最大值
    private int startIndex;//起始索引
    private int endIndex;//结束索引
    public Block(){

    }

    public Block(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * 获取
     * @return max
     */
    public int getMax() {
        return max;
    }

    /**
     * 设置
     * @param max
     */
    public void setMax(int max) {
        this.max = max;
    }

    /**
     * 获取
     * @return startIndex
     */
    public int getStartIndex() {
        return startIndex;
    }

    /**
     * 设置
     * @param startIndex
     */
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * 获取
     * @return endIndex
     */
    public int getEndIndex() {
        return endIndex;
    }

    /**
     * 设置
     * @param endIndex
     */
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }

    public String toString() {
        return "Block{max = " + max + ", startIndex = " + startIndex + ", endIndex = " + endIndex + "}";
    }
}
