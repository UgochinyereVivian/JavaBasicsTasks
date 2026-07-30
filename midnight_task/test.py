import unittest


class TestDiscountedPrice(unittest.TestCase):

    def test_save10_discount(self):
        self.assertEqual(get_discounted_price("Bag", 100, "SAVE10"), 90)

    def test_halfoff_discount(self):
        self.assertEqual(get_discounted_price("Shoe", 100, "HALFOFF"), 50)

    def test_invalid_promo_code(self):
        self.assertEqual(get_discounted_price("Phone", 100, "WELCOME"), 100)

    def test_empty_promo_code(self):
        self.assertEqual(get_discounted_price("Book", 50, ""), 50)

    def test_zero_price(self):
        self.assertEqual(get_discounted_price("Pen", 0, "SAVE10"), 0)


if __name__ == "__main__":
    unittest.main()
