//Better Appraoch
//Using hashing store count of each element
public class Better {
    
    static void find_Repeating_Missing(int arr[]){
        int n = arr.length;
        int repeating = -1;
        int missing = -1;
        int hash[] = new int[n+1];

        for(int i=0;i<n;i++){
            hash[arr[i]]++;
        }

        for(int i=1;i<=n;i++){
            if (hash[i] == 2)repeating = i;
            else if(hash[i] == 0)missing = i;
        }
        System.out.println(repeating);
        System.out.println(missing);
    }
    public static void main(String[] args) {
        int arr[] = {4,3,6,2,1,1};
        find_Repeating_Missing(arr);

    }
}
