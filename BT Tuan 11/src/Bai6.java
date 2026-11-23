import java.util.*;
class Running_median {
    static class Node{
        int value;
        int index;
        Node(int value,int index){
            this.value = value;
            this.index = index;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int N = sc.nextInt();
        Comparator<Node> nodeComparator = (a,b) -> {
            if (a.value != b.value){
                return Integer.compare(a.value,b.value);
            }
            return Integer.compare(a.index,b.index);
        };
        TreeSet<Node> leftSet = new TreeSet<>(nodeComparator);
        TreeSet<Node> rightSet = new TreeSet<>(nodeComparator);
        for (int i = 0; i < N; i++){
            int num = sc.nextInt();
            Node current = new Node(num,i);
            if (leftSet.isEmpty() || current.value <= leftSet.last().value){
                leftSet.add(current);
            } else {
                rightSet.add(current);
            }
            if (leftSet.size() > rightSet.size() + 1){
                rightSet.add(leftSet.pollLast());
            } else if (leftSet.size() < rightSet.size()){
                leftSet.add(rightSet.pollFirst());
            }


        }
        double median;
        if (leftSet.size() > rightSet.size()) {
            median = leftSet.last().value;
        } else {
            median = (leftSet.last().value + rightSet.first().value) / 2.0;
        }
        System.out.println(median);


    }


}
