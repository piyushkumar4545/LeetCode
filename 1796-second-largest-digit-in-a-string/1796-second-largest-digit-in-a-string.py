class Solution:
    def secondHighest(self, s: str) -> int:
        digits = set()

        for ch in s:
            if ch.isdigit():
                digits.add(int(ch))

        digits = sorted(digits, reverse=True)

        return digits[1] if len(digits) >= 2 else -1