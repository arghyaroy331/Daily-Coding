class Solution {
    public int firstMatchingIndex(String s) {
        return IntStream.rangeClosed(0, s.length() / 2).filter(i -> s.charAt(i) == s.charAt(s.length() - i - 1)).findFirst().orElse(-1);
    }
}