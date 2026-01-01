
import java.util.ArrayList;
import java.util.List;

class Optimal{

    static List<Integer> spiralMatrix(int arr[][]){

        
        int n = arr.length;
        int m = arr[0].length;
        List<Integer> ans = new ArrayList<>();
        int left = 0;
        int top = 0;
        int right = m-1;
        int bottom = n-1;

        while(left<=right && top <=bottom){
            for(int i=left;i<=right;i++){
                ans.add(arr[top][i]);
            }
            top++;

            for(int i=top;i<=bottom;i++){
                ans.add(arr[i][right]);
            }
            right--;

            if (top<=bottom) {
                for(int i=right ; i>=left; i--){
                    ans.add(arr[bottom][i]);
                }
                bottom--;
            }

            if (left<=right) {
                for(int i=bottom ; i>=top; i--){
                    ans.add(arr[i][left]);  
                }
                left++;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},
                        {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
        List<Integer> ans = spiralMatrix(arr);
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
    }                                
}