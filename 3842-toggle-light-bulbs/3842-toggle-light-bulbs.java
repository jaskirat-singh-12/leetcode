class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] isOn = new int[101];
        Arrays.fill(isOn, 1);

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < bulbs.size(); i++) {
            isOn[bulbs.get(i)]++;
        }
        for(int i = 1; i < isOn.length; i++) {
            if(isOn[i] % 2 == 0) {
                ans.add(i);
            }
        }

        return ans;

    }
}