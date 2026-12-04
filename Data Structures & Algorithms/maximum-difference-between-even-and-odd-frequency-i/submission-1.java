class Solution {
    public int maxDifference(String s) {
        Map<Character, Integer> count = new HashMap<>();
        int odd = Integer.MIN_VALUE;
        int even = Integer.MAX_VALUE;

        for (int i = 0; i < s.length(); i++)
        {
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : count.entrySet())
        {
            Character c = entry.getKey();
            Integer cnt = entry.getValue();

            if ((cnt & 1) == 1)
            {
                odd = Math.max(odd, cnt);
            }
            else
            {
                even = Math.min(even, cnt);
            }
        }

        return odd - even;
    }
}