n, t = map(int, input().split())
a = list(map(int, input().split()))
l, max_len, win_sum = 0, 0, 0
for r in range(n):
    win_sum += a[r]
    while l < n and win_sum > t:
        win_sum -= a[l]
        l += 1
    max_len = max(max_len, r-l+1)
print(max_len)

