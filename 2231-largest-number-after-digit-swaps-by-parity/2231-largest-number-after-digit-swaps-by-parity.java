class Solution {
    static void reverse(int[] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
        }
    }   
    public int largestInteger(int num) {
        int copy=num;
        int count=0;
        while(num>0){
            count++;
            num/=10;
        }
        int[] arr= new int[count];
        for(int i=0;i<arr.length;i++){
            arr[i]=copy%10;
            copy/=10;
        }
        reverse(arr);
        for(int i=0;i<arr.length;i++){
            //int largest=0;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]%2!=0 && (arr[i]<arr[j] && arr[j]%2!=0)){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
                if(arr[i]%2==0 && (arr[i]<arr[j] && arr[j]%2==0)){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        int res=0;
        for(int i:arr){
            res=res*10+i;
        }
        return res;
    }
}