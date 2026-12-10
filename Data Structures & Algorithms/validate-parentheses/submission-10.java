class Solution {
    public boolean isValid(String s) {
        List<Character> stack = new ArrayList<>();
        Map<Character, Character> closed = Map.of(')', '(', '}', '{', ']', '[');

        for (int i = 0; i < s.length(); i++)
        {
            var ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[')
            {
                stack.add(ch);
            }
            else
            {
                if (!stack.isEmpty())
                {
                   var end = stack.removeLast();
                    if (!end.equals(closed.get(ch)))
                    {
                        return false;
                    }
                }
                else
                {
                    return false;
                }
            }
        }

        return stack.size() == 0;
    }
}
