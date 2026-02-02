package test_1;

public class test1_30_4 {
    public static void main(String[] args) {
        int []arr = {1,2,3,5,7,9,10};
        int count = 0;
        int maxcount = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]%2==1){
                count++;
                if(maxcount<count){
                    maxcount=count;
                }
            }
            else{
                count=0;
            }
        }
        if(maxcount>=3){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
