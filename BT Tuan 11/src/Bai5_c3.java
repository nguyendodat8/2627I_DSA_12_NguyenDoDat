import java.util.*;

class Result3 {
    public static List<Integer> missingNumbers(List<Integer> arr,List<Integer> brr){
        int min = brr.get(0);
        for (int num : brr){
            if (num < min){
                min = num;
            }
        }
        int[] count = new int[101];
        for (int num : brr){
            count[num-min]++;
        }
        for (int num : arr){
            count[num - min]--;
        }
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < count.length; i++){
            if(count[i] > 0){
                missing.add(i+min);
            }
        }
        return missing;
    }

}
class Solution3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++){
            if (sc.hasNextInt()){
                a.add(sc.nextInt());

            }


        }
        int k = sc.nextInt();
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < n; i++){
            if (sc.hasNextInt()){
                b.add(sc.nextInt());

            }
        }
        System.out.println(Result3.missingNumbers(a,b));

    }
}
