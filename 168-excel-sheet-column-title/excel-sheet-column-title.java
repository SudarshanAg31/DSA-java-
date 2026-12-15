class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        while (columnNumber > 0) {
            columnNumber--;
            int x = columnNumber % 26;
            ans.append(alphabet.charAt(x));
            columnNumber /= 26;
        }
        return ans.reverse().toString();
    }
}