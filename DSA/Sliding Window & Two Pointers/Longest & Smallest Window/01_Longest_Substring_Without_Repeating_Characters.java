// Problem Statement : Given a string S. Find the length of the longest substring without repeating characters.

// Example 1:

// Input : S = "abcddabac"
// Output : 4
// Explanation : The answer is "abcd" , with a length of 4.

// Example 2:

// Input : S = "aaabbbccc"
// Output : 2
// Explanation : The answers are "ab" , "bc". Both have maximum length 2.

class Main {

    // ================================= Brute Force Approach ==================================

        public static int longestSubstring(String str){

            int maxLength = 0;

            StringBuilder sb = new StringBuilder(str);

            for(int index_1 = 0 ; index_1 < str.length() ; index_1++){
                int[] hashCharacters = new int[256];

                for(int index_2 = index_1 ; index_2 < str.length() ; index_2++){

                    if(hashCharacters[sb.charAt(index_2)] == 1){                               // T.C = O(N * N), S.C = O(256)
                        break;
                    }

                    maxLength = Math.max(maxLength, index_2 - index_1 + 1);
                    hashCharacters[sb.charAt(index_2)] = 1;

                }
            }  

            return maxLength;
        }

    // =============================== Better Approach ==========================================

    public static void main(String[] args) {
        
        String str = "aaabbbccc";
        
        int result = longestSubstring(str);

        System.out.println(result);

    }
}