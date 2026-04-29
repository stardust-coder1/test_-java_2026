public class test4_28_2 {
    public static void main(String[] args) {
        int []arr = {
                18, 12, 25,
                33, 29, 46, 41, 38,
                60, 55
        };
        //设置目标查找
        int number = 60;
        Block b1 = new Block(25,0,2);
        Block b2 = new Block(46,3,7);
        Block b3 = new Block(60,8,9);

        Block[]blockArr = {b1,b2,b3};
        int index = getIndexBlock(blockArr,arr,number);
        System.out.println(index);

    }
    //找到目标值的具体索引
    public static int getIndexBlock(Block[]blockArr,int []arr,int number){
        int indexBlock = findIndexBlock(blockArr,number);
        if (indexBlock == -1){
            //表示number不在数组中
            return -1;
        }
        //获取这一块的初始索引和终止索引
        int startIndex =blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();
        for (int i = startIndex; i <= endIndex; i++) {
            if(arr[i] == number){
                return i;
            }
        }
        return -1;
    }
    //找到目标值在哪个块中
    public static int findIndexBlock(Block[]blockArr,int number){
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
