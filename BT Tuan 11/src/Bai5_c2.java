import java.util.*;

class Result2 {
    public static List<Integer> missingNumbers(List<Integer> arr,List<Integer> brr){
        Collections.sort(arr);
        Collections.sort(brr);
        List<Integer> missing = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (j < brr.size()){
            if (i > arr.size() || !arr.get(i).equals(brr.get(j))) {
                int val = brr.get(j);
                if (missing.isEmpty() || missing.get(missing.size() - 1) != val) {
                    missing.add(val);
                }
                j++;
            } else {
                i++;
                j++;

            }

        }
        return missing;
    }
}
class Solution2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> c = new ArrayList<>();
        List<Integer> d = new ArrayList<>();
        for (int i = 0; i < n; i++){
            if (sc.hasNextInt()){
                c.add(sc.nextInt());
            }
        }
        int k = sc.nextInt();
        for (int j = 0; j < k; j++){
            if (sc.hasNextInt()){
                d.add(sc.nextInt());
            }
        }
        System.out.println(Result2.missingNumbers(c,d));

    }
}
