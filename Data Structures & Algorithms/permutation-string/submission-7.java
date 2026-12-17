

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        if (s1.isEmpty()) {
            return true;
        }

        HashMap<Character, Integer> charMap = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }

        int leftPointer = 0;
        int rightPointer = 0;
        int remaining = s1.length();

        while (rightPointer < s2.length()) {
            char c1 = s2.charAt(rightPointer);

            // Handle karakter yang tidak valid
            if (!charMap.containsKey(c1)) {
                while (leftPointer < rightPointer) {
                    char c = s2.charAt(leftPointer);
                    charMap.put(c, charMap.get(c) + 1);

                    leftPointer++;
                    remaining++;
                }

                leftPointer = rightPointer + 1;
            }

            // Handle karakter yang valid
            else {
                // Handle frequency yang sudah habis
                while (charMap.get(c1) <= 0) {
                    char c = s2.charAt(leftPointer);
                    charMap.put(c, charMap.get(c) + 1);

                    leftPointer++;
                    remaining++;
                }

                charMap.put(c1, charMap.get(c1) - 1);
                remaining--;

                if (remaining == 0) {
                    return true;
                }
            }

            rightPointer++;
        }

        return false;
    }
}