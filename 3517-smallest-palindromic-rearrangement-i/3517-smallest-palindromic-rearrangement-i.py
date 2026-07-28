class Solution:
    def smallestPalindrome(self, s: str) -> str:
        n = len(s)
        sorted_half = "".join(sorted(s[: n // 2]))
        mid_char = s[n // 2] if n % 2 == 1 else ""
        return sorted_half + mid_char + sorted_half[::-1]
