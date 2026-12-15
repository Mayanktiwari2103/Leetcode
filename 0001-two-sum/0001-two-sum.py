class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        map={}
        for i in range(len(nums)):
            find=target-nums[i]
            if find in map:
                return (map[find],i)
            else:
                map[nums[i]]=i    
        
        