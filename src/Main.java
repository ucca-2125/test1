import java.util.List;

public class Main {
    static void main() {







    }

    public List<Integer> merge (List<Integer> list1, List<Integer> list2){

        int i = 0;
        int j = 0;
        List<Integer> res;


        if (i < list1.size() && j < list2.size()) {

            if (list1.get(i) > list2.get(j)) {
                res.add(list1.get(i));
                i++;
            }

            if (list1.get(i) < list2.get(j)) {
                res.add(list2.get(j));
                j++;
            }
        }

        if (i < list1.size()) {
            while (i < list1.size()) {
                res.add(list1.get(i));
                i++;
            }
        }

        if (j < list2.size()) {
            while (j < list2.size()) {
                res.add(list2.get(j));
                j++;
            }
        }

        return res;






    }

}
