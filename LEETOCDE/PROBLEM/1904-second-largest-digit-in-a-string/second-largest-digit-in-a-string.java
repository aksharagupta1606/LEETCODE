class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        int large = -1, largest = -1;


        for (char ch : arr) {
            int num = ch - '0';


            if (num >= 0 && num <= 9) {
                if (num > largest) {
                    large = largest;
                    largest = num;
                } else if (num < largest && num > large) {
                    large = num;
                }
            }
        }


        return large;
    }
}