import java.util.*;

class Result1 {
    public static List<Integer> missingNumbers(List<Integer> arr,List<Integer> brr){
        Map<Integer,Integer> map = new HashMap<>();
        for (int num : brr){
            if (map.containsKey(num)){
                map.put(num,map.get(num) + 1);
            } else {
                map.put(num,1);
            }
        }
        for (int num : arr){
            map.put(num,map.get(num) - 1);
        }
        List<Integer> missing = new ArrayList<>();
        for (Map.Entry<Integer,Integer> entry : map.entrySet()){
            if (entry.getValue() > 0){
                missing.add(entry.getKey());
            }
        }
        Collections.sort(missing);
        return missing;

    }

}
class Solution1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();

        for (int i = 0; i < n; i++){
            if (sc.hasNextInt()){
                a.add(sc.nextInt());

            }
        }
        int k = sc.nextInt();
        for (int j = 0; j < k; j++){
            if (sc.hasNextInt()){
                b.add(sc.nextInt());
            }
        }
        System.out.println(Result1.missingNumbers(a,b));

    }

}