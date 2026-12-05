class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        last_seen = {}
        left_pointer = 0 
        right_pointer = 0 
        max_uniq = 0 
        temp_uniq = 0 
        while right_pointer < len(s):

            if s[right_pointer] in last_seen:
                left_pointer = max(
                    left_pointer,
                    last_seen[s[right_pointer]] + 1
                )

            last_seen[s[right_pointer]] = right_pointer

            temp_uniq = right_pointer - left_pointer + 1
            max_uniq = max(max_uniq, temp_uniq)

            right_pointer += 1
        return max_uniq







        