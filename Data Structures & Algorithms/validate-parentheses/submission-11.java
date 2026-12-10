class Solution {
    public boolean isValid(String s) {
        List<Character> stack = new ArrayList<>();
        Map<Character, Character> closed = Map.of(')', '(', '}', '{', ']', '[');

        for (int i = 0; i < s.length(); i++)
        {
            var ch = s.charAt(i);
            if (closed.containsKey(ch))
            {
                if (!stack.isEmpty() && stack.getLast() == closed.get(ch))
                {
                    stack.removeLast();
                }
                else
                {
                    return false;
                }
            }
            else
            {
                stack.add(ch);
            }
        }

        return stack.size() == 0;
    }
}
