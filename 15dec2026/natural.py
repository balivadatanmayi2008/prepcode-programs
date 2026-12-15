def naturalnumbers(n):
    if n<=0:
        return 0
    else:
        return n+naturalnumbers(n-1) 
print(naturalnumbers(7))           