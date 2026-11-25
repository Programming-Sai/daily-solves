t = int(input())
for _ in range(t):
    n, d = map(int, input().split())
    a = sorted(list(map(int, input().split())))
    if a[-1] <= d:
        print("YES")
    elif n > 2 and (a[0] + a[1]) <= d:
        print("YES")
    else:
        print("NO")
