class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = dict()
        l = []
        for i in range(len(nums)):
            diff = target - nums[i]
            if diff in seen:
                l.append(i)
                l.append(seen[diff])
            else:
                seen.update({nums[i]: i})
        return l