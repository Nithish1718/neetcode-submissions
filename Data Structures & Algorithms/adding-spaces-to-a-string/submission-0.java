class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder result = new StringBuilder(s);

        for (int i = spaces.length - 1; i >= 0; i--) {
            result.insert(spaces[i], ' ');
        }

        return result.toString();
    }
}