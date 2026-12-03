class CountSquares:

    def __init__(self):
        # A map of maps
        self.points = {}

    def add(self, point: List[int]) -> None:
        # Extract the point
        x, y = point
        # The outer hashmap contains the x coordinate as the key
        inner = self.points.setdefault(x, {})
        # The inner hashmap contains the y coordinate as the key and 
        # the count of how many times the same point has been added.
        inner[y] = inner.setdefault(y, 0) + 1

    def count(self, point: List[int]) -> int:
        # Initialize the result
        res = 0
        # Extract the point we are trying to make squares out of
        x1, y1 = point
        # This map contains all y coordinates on the same x coordinate
        column = self.points.get(x1, {})
        # Iterate through these y coordinates, with their counts (if they contain duplicate points)
        for y2, cnt in column.items():
            # Find the height difference between the given y coordinate and the potential
            # y coordinate
            side = y2 - y1
            # If the side is 0, we are referring to the same point, so continue.
            if side == 0:
                continue
            
            # The square can be formed to the right or the left of the given point.
            x3, x4 = x1 + side, x1 - side
            # Iterate through the two potential candidates.
            for x in (x3, x4):
                # Find the map the contains the potential x point.
                counts = self.points.get(x, {})
                # If this x coordinate exists in our map, then get the counts that
                # correspond to (x3, y1), (x3, y2), (x4, y1), (x4, y2), and the original (x1, y2).
                # Multiply them all together to factor in potential duplicate points.
                res += cnt * counts.get(y1, 0) * counts.get(y2, 0)
        
        return res