
import java.util.ArrayList;

class Bruteforce{
    static ArrayList<Integer> leadersInArray(int arr[]){
        ArrayList<Integer> temp = new ArrayList<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            boolean leader = true;
            for(int j=i+1;j<n;j++){
                if (arr[j]>arr[i]) {
                    leader = false;
                    break;
                }
            }
            if (leader==true) {
                temp.add(arr[i]);
            }
        }
        return temp;
    }
    public static void main(String[] args) {
        int arr[] = {10,22,12,3,0,6};
        ArrayList<Integer> list = leadersInArray(arr);
        System.out.println(list);
    }
}