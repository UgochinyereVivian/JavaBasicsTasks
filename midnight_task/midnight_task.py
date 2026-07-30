def converter(temperature, threshold, unit  = 'C'):
    if unit.upper == 'C':
        converted_temperature = (celcius * 9/5) + 32
    else:
        converted_temperature = celcius = (temperature - 32) * 5/9

    if converted_temperature < threshold:
        return "cold advisory"
    return "heat alert"



def is_palindrome_prime(number):
    if number < 2:
        return False
    
    if str(number) != str(number)[::-1]:
        return False

    for divisor in range(2, int(number) ** 0.5 + 1):
        if number % divisor == 0:
            return False
    return True



def get_discounted_price(item_name, original_price, promo_code):

    if promo_code == "SAVE10":
        return original_price * 0.90

    if promo_code == "HALFOFF":
        return original_price * 0.50

    return original_price



