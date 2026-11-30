class Solution:
    def multiply(self, num1: str, num2: str) -> str:
        # Handle base case
        if num1 == "0" or num2 == "0":
            return "0"
        
        # The maximun length of the new digit is is the sum of the 
        # lengths of the digits being multiplied.
        res = [0] * (len(num1) + len(num2))
        # To make it easier, we are going to reverse the list and work
        # backward.
        num1, num2 = num1[::-1], num2[::-1]

        # Iterate through the strings
        for i1 in range(len(num1)):
            for i2 in range(len(num2)):
                # Calculate the digit in the current step of the multiplication
                digit = int(num1[i1]) * int(num2[i2])
                # Where the value of the current digit goes corresponds to 
                # the addition of the indices. We add the current value to the
                # digit in case there was a carry from previous iterations.
                res[i1 + i2] += digit
                # We handle the carry by pushing the most significant digit to
                # the right of the current index.
                res[i1 + i2 + 1] += res[i1 + i2] // 10
                # Once we take care of the carry, we mod the current value by 10 to
                # get the least significant digit.
                res[i1 + i2] %= 10
        
        # At the beginning, we sized the array based on the maximum length digit
        # the result could be. Here we pop leading zeros if the extra space was
        # not needed.
        while res[-1] == 0:
            res.pop()
        
        # We convert res to a list of characters characters. The original res is
        # also reversed since we built the solution in reverse order.
        res = map(str, res[::-1])
        # Convert res to a string and return.
        return "".join(res)