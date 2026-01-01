import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Better {

    static List<Integer> find_Majority(int arr[]){
        int n = arr.length;
        int mini = (int) n/3 + 1;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int value = map.getOrDefault(arr[i], 0);
            map.put(arr[i], value+1);
            if (map.get(arr[i]) == mini) {
                list.add(arr[i]);
            }
            if(list.size() > 2)break;
        }
        return list;
    }
    public static void main(String[] args) {
        int arr[] = {1,1,1,1,1,1,2,1,2,2,2,2,2,3,3,3};
        List<Integer> ans = find_Majority(arr);
        System.out.println(ans);
    }
}
