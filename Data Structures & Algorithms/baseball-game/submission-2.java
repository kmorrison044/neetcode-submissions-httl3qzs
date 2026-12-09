class Solution {
    public int calPoints(String[] operations) {
        List<Integer> stack = new ArrayList<>();

        for (int i = 0; i < operations.length; i++)
        {
            var n = stack.size();
            switch (operations[i].charAt(0))
            {
                case '+' -> stack.add(stack.get(n - 1) + stack.get(n - 2));
                case 'D' -> stack.add(stack.get(n - 1) * 2);
                case 'C' -> stack.removeLast();
                default -> stack.add(Integer.parseInt(operations[i]));
            }
        }

        int res = 0;
        for (int n : stack)
        {
            res += n;
        }

        return res;
    }
}