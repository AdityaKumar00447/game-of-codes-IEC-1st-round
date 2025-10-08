public class QuestionC {
    public static void minMax(int arr[]){
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            min = Math.min(arr[i], min);
            max = Math.max(arr[i],max);
        }
        System.out.println("Min = "+(min)+", Max = "+(max));
    }
    public static void main(String[] args) {
        int []arr1= {1,2,3,4,5};
        int []arr2= {4,22,8,2,15};
        minMax(arr1);
        minMax(arr2);
    }
}
