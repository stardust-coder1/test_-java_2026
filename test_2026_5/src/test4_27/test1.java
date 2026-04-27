package test4_27;

public class test1 {
    public static void main(String[] args) {
        int []arr = {23,56,78,81,29,89,76,69};
        int target = 81;
        System.out.println(basicResearch(arr,target));
    }
    public static int basicResearch(int []array,int target){
        for (int i = 0; i < array.length; i++) {
            if(array[i]==target){
                return i;

            }
        }
        return -1;
    }

}
