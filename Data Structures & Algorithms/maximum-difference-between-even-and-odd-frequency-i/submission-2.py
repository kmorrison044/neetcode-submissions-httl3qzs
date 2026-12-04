class Solution:
    def maxDifference(self, s: str) -> int:
        count = {}
        # Get a count of all occurrences of each character
        for c in s:
            count[c] = count.get(c, 0) + 1
        
        # Set default values for max/min calcs
        odd = float("-inf")
        even = float("inf")

        # Iterate through every character and count in the hashmap
        for c, cnt in count.items():
            # If the count of this character is odd, then calculate
            # the max value of the odd count.
            if cnt & 1:
                odd = max(odd, cnt)
            else:
                # Otherwise if it is even, find the minimum value of the even count
                even = min(even, cnt)
        
        # Return the max odd versus min even to get the max difference.
        return odd - even