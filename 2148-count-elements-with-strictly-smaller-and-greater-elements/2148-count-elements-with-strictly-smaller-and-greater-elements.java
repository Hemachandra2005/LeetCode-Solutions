class Solution {
    public int countElements(int[] arr) {
        int n=arr.length;
        int minvalue=Integer.MAX_VALUE,maxvalue=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]<minvalue){
                minvalue=arr[i];
            }
            if(arr[i]>maxvalue){
                maxvalue=arr[i];
            }

        }
        int count=0;

        for(int x:arr){
            if(x<maxvalue &&x>minvalue){
                count++;
            }
        }
        return count;
        
    }
}