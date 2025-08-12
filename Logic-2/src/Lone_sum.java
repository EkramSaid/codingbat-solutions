def lone_sum(a, b, c):
sum_total = 0

        if a != b and a != c:
sum_total += a
    if b != a and b != c:
sum_total += b
    if c != a and c != b:
sum_total += c

    return sum_total
