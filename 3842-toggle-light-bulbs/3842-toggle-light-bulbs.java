class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] light = new boolean[101];

        for(int bulb : bulbs) {
            light[bulb] = !light[bulb];
        }

        List<Integer> result = new ArrayList<>();

        for(int nums = 1; nums<=100; nums++) {
            if(light[nums]) {
                result.add(nums);
            }
        }

        return result;
    }
}