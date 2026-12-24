class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (int i = 0; i < strs.size(); i++) {
            String s = strs.get(i);
            encoded.append(s.length()).append('#').append(s);
        }
        return encoded.toString();

    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));
            int start = j + 1;
            int end = start + len;

            decoded.add(str.substring(start, end));
            i = end;
        }

        return decoded;

    }
}
