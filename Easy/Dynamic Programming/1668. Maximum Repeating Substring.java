class Solution {
    public int maxRepeating(String sequence, String word) {

        int count = 0;
        if(sequence.equals(word)){
            return 1;
        }
        String word1 = word;
        int i = 0;
        for (i = 0; i <= sequence.length() - word.length(); i++) {
            
            String s = sequence.substring(i, i + word.length());
            if (s.equals(word)) {
                count++;
                word = word.concat(word1);
                i=-1;
            }
        }

        return count;
    }
}

// class Solution {
//     public int maxRepeating(String sequence, String word) {
//         int count = 0;
//         String repeated = word;

//         while (sequence.contains(repeated)) {
//             count++;
//             repeated += word;
//         }

//         return count;
//     }
// }