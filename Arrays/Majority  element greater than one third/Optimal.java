//Element appearing >n/3 times

import java.util.ArrayList;
import java.util.List;

class Optimal{
    
    static List<Integer> find_Majority(int arr[]){
        List<Integer> list = new ArrayList<>();
        
        int cnt_1 = 0;
        int cnt_2 = 0;
        int candidate_1 = 0;
        int candidate_2 = 0;

        for(int i=0;i<arr.length;i++){
            if(cnt_1 == 0 && arr[i] != candidate_2){
                cnt_1 = 1;
                candidate_1 = arr[i];
            }
            else if (cnt_2 ==0 && arr[i] != candidate_2) {
                cnt_2 = 1;
                candidate_2 = arr[i];
            }
            else if(candidate_1 == arr[i]){
                cnt_1++;
            }
            else if(candidate_2 == arr[i]){
                cnt_2++;
            }
            else{
                cnt_1--;
                cnt_2--;
            }
        }
        cnt_1 = 0;
        cnt_2 = 0;
        for(int i=0;i<arr.length;i++){
            if(candidate_1 == arr[i])cnt_1++;            
            if(candidate_2 == arr[i])cnt_2++;
        }

        int mini = (int) (arr.length/3);
        if(cnt_1 > mini)list.add(candidate_1);
        if(cnt_2 > mini)list.add(candidate_2);

        return list;
    }

    public static void main(String[]args) {

        int arr[] = {1,1,1,1,2,3,3,3};
        List<Integer> ans = find_Majority(arr);
        System.out.println(ans);
    }
}