t = int(input())
for _ in range(t):
    n = int(input())
    a = list(map(int, input().split()))
    maxes, steps = sorted([(a[i], i) for i in range(n)]), 0
    while n > 0:
        if maxes[-1][1] >= n:
            maxes.pop()
            continue
        # if _ == t-1: 
            # print(n, maxes[-1][1], n - maxes[-1][1], steps, maxes)
        n -= (n-maxes[-1][1])
        maxes.pop()
        steps += 1
    print(steps)