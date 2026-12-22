import java.util.*;

class Solution {
    public int findJudge(int n, int[][] trust) {
        if (trust == null || trust.length == 0) {
            if(n==1)
            return n;

            return -1;
        }
        

        HashMap<Integer, ArrayList<Integer>> hm = new HashMap<>();
        for (int[] x : trust) {
            ArrayList<Integer> l1 = hm.getOrDefault(x[0], new ArrayList<>());
            l1.add(x[1]);
            hm.put(x[0], l1);
        }

        ArrayList<Integer> res1 = search(hm);
        Iterator<Integer> it = res1.iterator();
        Set<Integer> keys = hm.keySet();
        Collection<ArrayList<Integer>> values = hm.values();

        while (it.hasNext()) {
            Integer k = it.next();
            Iterator<ArrayList<Integer>> it1 = values.iterator();
            boolean flag = true;

            while (it1.hasNext()) {
                ArrayList<Integer> list = it1.next();
                if (!list.contains(k)) {
                    flag = false;
                    break;
                }
            }
            if (flag && keys.size() == n - 1) {
                return k;
            }

        }

        return -1;

    }

    public ArrayList<Integer> search(HashMap<Integer, ArrayList<Integer>> hm) {
        Set<Integer> keys = hm.keySet();
        ArrayList<Integer> res = new ArrayList<>();
        for (int i : keys) {
            ArrayList<Integer> l1 = hm.get(i);
            // visited[i]= true;
            Iterator<Integer> it = l1.iterator();
            while (it.hasNext()) {
                Integer k = it.next();
                if (null == hm.get(k)) {
                    res.add(k);
                }
            }

        }
        return res;
    }
}


// class Solution {
//     public int findJudge(int n, int[][] trust) {

//         int[] degree = new int[n + 1];

//         for (int[] t : trust) {
//             degree[t[0]]--;
//             degree[t[1]]++;
//         }

//         for (int i = 1; i <= n; i++) {
//             if (degree[i] == n - 1) {
//                 return i;
//             }
//         }

//         return -1;
//     }
// }