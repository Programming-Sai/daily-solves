import bisect

t = int(input())
for _ in range(t):
    n, q = map(int, input().split())
    a = sorted(map(int, input().split()), reverse=True)
    for i in range(1, n): a[i] += a[i-1]
    for _ in range(q):
        x = int(input())
        if a[-1] < x:
            print(-1)
        else:
            print(bisect.bisect_left(a, x)+1)

        

