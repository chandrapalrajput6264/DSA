class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        char[] arr = s.toCharArray();

        backtrack(arr, 0, result);

        return result;
    }

    private void backtrack(char[] arr, int index, List<String> result) {
        if (index == arr.length) {
            result.add(new String(arr));
            return;
        }

        char c = arr[index];

        if (Character.isLetter(c)) {
            arr[index] = Character.toLowerCase(c);
            backtrack(arr, index + 1, result);

            arr[index] = Character.toUpperCase(c);
            backtrack(arr, index + 1, result);

            arr[index] = c;
        } else {
            backtrack(arr, index + 1, result);
        }
    }
}