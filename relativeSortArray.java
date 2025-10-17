import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr2.length; i++) {
            map.put(arr2[i], i);
        }

        ArrayList<Integer> extra = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        for (int x : arr1) {
            if (!map.containsKey(x)) {
                extra.add(x);
            } else {
                list.add(x);
            }
        }

        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return map.get(o1) - map.get(o2);
            }
        });
        Collections.sort(extra);

        list.addAll(extra);

        int i = 0;
        for (int x : list) {
            arr1[i++] = x;
        }

        return arr1;
    }
}
