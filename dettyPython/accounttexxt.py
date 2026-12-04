import unittest

class AccountTest(unittest.TestCase):

    def test_that_our_test_work(self):

        self.assertTrue(True)
        self.assertEqual(2, 2)


if __name__ == "__main__":
    unittest.main()