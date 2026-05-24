q= int(input())
for _ in range(q):
    n, t = map(int, input().split())
    a = list(map(int, input().split()))
    b = list(map(int, input().split()))
    # print(t, min(a))
    if t < min(a): 
        print(-1)
        continue
    max_i, max_b_i = -1, 0,  
    for i in range(n):
        if i + a[i] <= t:
            if b[i] > max_b_i:
                max_b_i = b[i]
                max_i = i
    if max_i == -1:
        print(-1)
    else:
        print(max_i + 1)

