import java.util.*;

class Result {
    public static int pairs(int k, List<Integer> arr){
        Map<Integer,Integer> map = new HashMap<>();
        for (int num : arr){
            map.put(num,1);
        }
        int count = 0;
        for (int num : arr){
            if (map.containsKey(num + k)){
                count++;
            }
        }
        return count;

    }

}
class Solution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        List<Integer> lst = new ArrayList<>();
        for (int i = 0; i < n; i++){
            lst.add(sc.nextInt());
        }
        int result = Result.pairs(k,lst);
        System.out.println(result);


    }
}
