public class BinaryS {

    public static void main(String[] args) {
        int [] nums1 = {5,4,7,3,8};
        sortA(nums1);
        for (int n : nums1){
            System.out.print(n+" ");
        }
        System.out.println( );
       System.out.println(searchB(nums1,7));
    }
     
    public static int [] sortA(int [] data){
        for (int i = 1;i<data.length; i++){
            int key = data[i];
            int j = i-1;
            while (j >=0&& data[j] > key){
                data [j + 1] = data[j];
                j--;
            }
            data[j + 1]= key;
        }
        System.out.println(searchB(data,3));
        return data;
    }

    public static int searchB(int [] data, int target){
        int low = 0;
        int high = data.length-1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(data[mid]==target) return mid;
            if(data[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}