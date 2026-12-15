class Solution:
    def maxSubArray(self, nums: list[int]) -> int:
        sum=0
        maxsum=float('-inf')

        for i in range(len(nums)):
            sum+=nums[i]
            maxsum=max(maxsum,sum)
            if sum<0:
                sum=0
        return maxsum