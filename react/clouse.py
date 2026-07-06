def outer():
    a = 10
    def inner():
        b = 5
        print(a+b)

    return inner
inner = outer() #inner should not have access of a because outer has completed it's execution and the a should be gone from call stack
inner()

