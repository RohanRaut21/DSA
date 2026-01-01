
import java.util.List;

class dsa{

    static List<Integer> 
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int n = arr.length;
        int m = arr[0].length;
        List<Integer> ans= spiral_Transversal(arr);
        for(int x:ans){
            System.out.print(ans);
        }
    }
}