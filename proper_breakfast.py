def collection(numbers):
    
    collect= [] 
    for number in numbers:
        if number % 2 == 0:
            collect.append("true")
        else:
    return collect
    
print(collection([12,13,14,15,16]))
