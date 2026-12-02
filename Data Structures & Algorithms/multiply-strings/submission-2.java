class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0"))
        {
            return "0";
        }

        int[] res = new int[num1.length() + num2.length()];
        num1 = new StringBuilder(num1).reverse().toString();
        num2 = new StringBuilder(num2).reverse().toString();
        for (int it1 = 0; it1 < num1.length(); it1++)
        {
            for (int it2 = 0; it2 < num2.length(); it2++)
            {
                res[it1 + it2] += (num1.charAt(it1) - '0') * (num2.charAt(it2) - '0');
                res[it1 + it2 + 1] += res[it1 + it2] / 10;
                res[it1 + it2] %= 10;
            }
        }

        int i = res.length - 1;
        while (i >= 0 && res[i] == 0)
        {
            i--;
        }

        StringBuilder sb = new StringBuilder();
        while (i >= 0)
        {
            sb.append(res[i--]);
        }

        return sb.toString();
    }
}
