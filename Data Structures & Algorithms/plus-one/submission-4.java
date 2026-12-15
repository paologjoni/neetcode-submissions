class Solution {
    public int[] plusOne(int[] digits) {
        String orig = Arrays.toString(digits).replaceAll("\\[|\\]|,|\\s", "");

        long num = Long.parseLong(orig)+1;

        int[] dig = Long.toString(num)
                      .chars()
                      .map(c -> c - '0')
                      .toArray();

        return dig;
    }
}
