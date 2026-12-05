public class binary {
    public static int binarySearch(int numbers[],int key){
        int start = 0, end = numbers.length-1;
        while( start<=end){
          int mid = ( start+end)/2;
          if(numbers[mid]==key){
            return mid;
          }
          if( numbers[mid]<key){
            start = mid+1;
          }
          else{
            end= mid-1;
          }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = {14,10,8,6,4,2};
        int key= 18;
        System.out.println("index of key:"+binarySearch(numbers,key));
        
    }
    
}
