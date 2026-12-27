# Two Sum
# https://leetcode.com/problems/two-sum/
#
# Remember the position of each number. For every new number, check whether
# the one that completes the target has been seen already.
# Time: O(n)  Space: O(n)


class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}
        for index, number in enumerate(nums):
            if target - number in seen:
                return [seen[target - number], index]
            seen[number] = index
        return []
