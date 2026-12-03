class CountSquares {
    private Map<Integer, Map<Integer, Integer>> points;

    public CountSquares() {
        points = new HashMap<>();
    }
    
    public void add(int[] point) {
        int x = point[0], y = point[1];
        Map<Integer, Integer> inner = points.computeIfAbsent(x, k -> new HashMap<>());
        inner.put(y, inner.getOrDefault(y, 0) + 1);
    }
    
    public int count(int[] point) {
        int res = 0;
        int x1 = point[0], y1 = point[1];
        Map<Integer, Integer> column = points.getOrDefault(x1, new HashMap<>());
        for (Map.Entry<Integer, Integer> entry : column.entrySet())
        {
            int y2 = entry.getKey();
            int cnt = entry.getValue();
            int side = y2 - y1;
            if (side == 0)
            {
                continue;
            }

            int x3 = x1 + side, x4 = x1 - side;
            for (int x : new int[] {x3, x4})
            {
                Map<Integer, Integer> counts = points.getOrDefault(
                    x, new HashMap<>()
                );

                res += cnt * counts.getOrDefault(y2, 0) * counts.getOrDefault(y1, 0);
            }

        }
        
        return res;
    }
}
