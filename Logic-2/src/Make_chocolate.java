def make_chocolate(small, big, goal):

max_big_bars = goal // 5
        big_bars_used = min(big, max_big_bars)


remaining = goal - big_bars_used * 5


        if remaining <= small:
        return remaining
    else:
            return -1