//Bruteforce
//calcutate min = n/3
//Count each number if count is greater than min then add it to list 
//If list filled with two element then break out because only two majority elements are possible
import java.util.ArrayList;
import java.util.List;

public class Bruteforce {

    static List<Integer> find_Majority(int arr[]){
        int n = arr.length;
        int min = n/3;
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            if (!list.contains(arr[i])) {
                int cnt = 0;
                for(int j=0;j<n;j++){
                    if (arr[i] == arr[j]) {
                        cnt++;
                    }
                }
                if(cnt >min)list.add(arr[i]);
            }
            if(list.size() >min)break;
        }
        return list;
    }
    public static void main(String[] args) {
        int arr[] = {8,9,9,8,8,9,1,0};
        List<Integer> ans = find_Majority(arr);
        System.out.println(ans);
    }
}
