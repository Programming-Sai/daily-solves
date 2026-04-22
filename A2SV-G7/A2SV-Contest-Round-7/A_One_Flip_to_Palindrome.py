t = int(input())
for _ in range(t):
    n = int(input())
    s = input()
    # print(s)
    sign, l, r = None, 0, n-1
    while l < r:
        if sign and s[l] == s[r]:
            print("No");break
        if s[l] != s[r]:
            sign = True
        l += 1
        r -= 1
    else:
        print("Yes")


