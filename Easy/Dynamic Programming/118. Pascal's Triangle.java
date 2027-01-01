class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> l1 = new ArrayList<>();
        l1.add(new ArrayList<>(Arrays.asList(1)));
        return pascal(l1, numRows);
    }

    public static List<List<Integer>> pascal(List<List<Integer>> l1, int n) {

        if (n == 1) {
            return l1;
        }
        List<Integer> l2 = l1.get(l1.size() - 1);
        List<Integer> l3 = new ArrayList<>();
        l3.add(1);

        Iterator<Integer> it = l2.iterator();
        int sum = it.next();
        int temp1 = sum;

        while (it.hasNext()) {
            int temp2 = it.next();
            sum += temp2;
            l3.add(sum);
            sum -= temp1;
            temp1 = temp2;
        }
        l3.add(1);
        l1.add(l3);

        return pascal(l1, --n);
    }
}


// class Solution {
//     public List<List<Integer>> generate(int numRows) {

//         List<List<Integer>> result = new ArrayList<>();

//         for (int i = 0; i < numRows; i++) {

//             List<Integer> row = new ArrayList<>();

//             for (int j = 0; j <= i; j++) {

//                 if (j == 0 || j == i) {
//                     row.add(1);
//                 } else {
//                     List<Integer> prev = result.get(i - 1);

//                     row.add(prev.get(j - 1) + prev.get(j));
//                 }
//             }

//             result.add(row);
//         }

//         return result;
//     }
// }