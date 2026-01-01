class Bruteforce{
    static int max(int[] arr){
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < largest) {
                largest = arr[i];
            }
        }
        return largest;
    }
    static int sum(int[] arr){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
    static int fun(int[] books, int pages){
        int cnt = 1;
        int pagesStudent = 0;
        for (int i = 0; i < books.length; i++) {
            if (pagesStudent + books[i] <= pages) {
                pagesStudent += books[i];
            }
            else{
                cnt++;
                pagesStudent = books[i];
            }
        }
        return cnt;
    }
    static int minPages(int[] books, int student){
        if(books.length < student)return -1;
        int low = max(books);
        int high = sum(books);
        for(int i=low;i<=high;i++){
            int cntStudent = fun(books,i);
            if(cntStudent == student)return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] books = {25,46,28,49,24};
        int student = 4;   
        int ans = minPages(books, student);
        System.out.println(ans);
    }
}