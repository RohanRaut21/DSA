
import java.util.ArrayList;

class Optimal{
    static int[] rearrangeBySign(int arr[]){
        int n = arr.length;
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        //Seperating positives and negatives
        for(int i=0;i<n;i++){
            if (arr[i]<=0) {
                neg.add(arr[i]);
            }
            else{
                pos.add(arr[i]);
            }
        }
        
        if (pos.size()>=neg.size()) {
            for(int i=0;i<neg.size();i++){
                arr[2*i] = pos.get(i);
                arr[2*i+1] = neg.get(i);
            }
            int index = neg.size()*2;
            for(int i=neg.size();i<pos.size();i++){
                arr[index] = pos.get(i);
            }
        }
        else{
            for(int i=0;i<pos.size();i++){
                arr[2*i] = pos.get(i);
                arr[2*i+1] = neg.get(i);
            }
            int index = pos.size()*2;
            for(int i=pos.size();i<neg.size();i++){
                arr[index] = neg.get(i);
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int arr[] = {-4,-2,1,2,-3,-9,4};
        rearrangeBySign(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}