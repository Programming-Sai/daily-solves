t = int(input())
for _ in range(t):
    n = int(input())
    a = list(map(int, input().split()))
    evens = sum(1 for x in a if not (x%2))
    odds = sum(1 for x in a if (x%2))
    print(n - max(evens, odds))