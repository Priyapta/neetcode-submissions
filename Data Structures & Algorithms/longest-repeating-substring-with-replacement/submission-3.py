class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        last_seen = {}
        left_pointer = 0 
        right_pointer = 0 
        window_length = 0 
        max_freq = 0 
        remaining = 0 
        replacement = k

        max_replace = 0
        while right_pointer < len(s):
            char_left = s[left_pointer]
            char_right = s[right_pointer]

            if char_right not in last_seen: 
                last_seen[char_right] = 1

            elif char_right in last_seen:
                last_seen[char_right] += 1
              

            
           
      
            max_freq = max(last_seen.values())
            remaining = right_pointer - left_pointer+1  - max_freq

            while replacement < remaining:
                last_seen[char_left] -= 1
                left_pointer += 1
                char_left = s[left_pointer]

                max_freq = max(last_seen.values())
                remaining = right_pointer - left_pointer + 1 - max_freq
            
            max_replace = max(right_pointer-left_pointer+1,max_replace)



            



                # left_pointer = min(
                #     left_pointer,
                #     last_seen[s[right_pointer]]
                # )
        
                 

            # last_seen[s[right_pointer]] = right_pointer

   

            right_pointer += 1
        return max_replace
        
        

        