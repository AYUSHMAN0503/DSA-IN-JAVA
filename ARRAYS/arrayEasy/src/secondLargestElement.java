public class secondLargestElement {
    public static int findSecondLargest(int[] arr){
        if(arr.length < 2){
            return -1;
        }
        int first = Integer.MIN_VALUE;
        int second = -1;

        for(int num : arr){
            if (num > first){
                second = first;
                first = num;
            } else if (num > second && num < first){
                second = num;
            }
        }
        return (second == Integer.MIN_VALUE) ? -1 : second;
    }
    public static int practice(int[] arr){
        if(arr.length<2){
            return -1;
        }
        int first = Integer.MIN_VALUE;
        int second = -1;
        for(int num: arr){
            if(num> first){
                second = first;
                first = num;
            } else if (num > second && num<first){
                second = num;
            }
        }
        return (second == Integer.MIN_VALUE)?-1: second;
    }

    public static void main(String[] args) {
        int[] arr1 = {10,5,25,65,55};
        int[] arr2 = {20,20,20};
        int[] arr3 = {5};

        System.out.println("the second largest element is: " + findSecondLargest(arr1));
        System.out.println("the second largest element is: " + findSecondLargest(arr2));
        System.out.println("the second largest element is: " + findSecondLargest(arr3));

    }
}
