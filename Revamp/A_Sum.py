"""
- De-Construction:
    + input: t- number of test cases, (a, b, c)- numbers to check
    + output: (YES, NO)- string answer of possibility
    + constraints: 0 <= (a, b, c) <= 20
    + operations: max, sorting, comparison
- Miniman structure:
    + with this am considering that we take the max item. check if the max - min  = the middle one.  or which ever is left. or max - min and see if 
    it is in the remaining colllection. we could have a set and then check if max - min is in the set. but that would not consider duplicates
    we could also sort the items. check max - min and see if the remining middle one is our result. he first is O(n) and the second is O(nlogn).
    however, the length is always going to be 3, so O(1) in either case. second would be better suited for duplicates it any.
- Invariant: 
    + sum of any 2 items should give you the last item
- Complexity:
    + O(1) since length of collection is 3 and is fixed
"""

t = int(input())
for _ in range(t):
    a, b, c = sorted(map(int, input().split()))
    if (c - a) == b:
        print("YES")
    else:
        print("NO")