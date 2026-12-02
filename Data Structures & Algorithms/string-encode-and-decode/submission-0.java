/*
To solve this problem, i encoded the length of the string and a delimiter (#) before every word. 
During decoding i knew that the length of word starts with the encoded number and delimiter, hence we get the decoded list of strings
*/
class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }
    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, j));
            int start = j + 1;
            res.add(str.substring(start, start + len));
            i = start + len;
        }
        return res;
    }
}