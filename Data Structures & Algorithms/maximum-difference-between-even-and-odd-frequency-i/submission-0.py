class Solution:
    def maxDifference(self, s: str) -> int:
        count = {}
        for c in s:
            count[c] = count.get(c, 0) + 1
        
        odd = float("-inf")
        even = float("inf")
        for c, cnt in count.items():
            if cnt & 1:
                odd = max(odd, cnt)
            else:
                even = min(even, cnt)
        
        return odd - even