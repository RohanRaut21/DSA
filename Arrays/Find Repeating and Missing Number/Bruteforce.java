//Bruteforce
//Range = 1-n
//Simply iterate through  an array and count each element
//If it appears twice note it as repeating 
//If count is zero note it as missing
class Bruteforce{
    
    static void find_Repeating_Missing(int arr[]){

        int missing = -1;
        int repeating = -1;
        int n = arr.length;
        for(int i=1;i<=n;i++){
            int count = 0;
            for(int j=0;j<n;j++){
                if(arr[j] == i){
                    count++;
                }
            }
            if (count == 2)repeating = i;
            else if(count ==0)missing = i;
        }
        System.out.println(repeating);
        System.out.println(missing);
    }
    public static void main(String[] args) {
        int arr[] = {4,3,6,2,1,1};
        find_Repeating_Missing(arr);
    }
}