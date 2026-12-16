class Solution {

    public String encode(List<String> strs) {
        StringBuilder st = new StringBuilder();

        for(String s: strs){
            st.append(s.length());
            st.append('#');
            st.append(s);
        }
        return st.toString();
    }

    public List<String> decode(String str) {
        List<String> lt = new ArrayList<>();

        int i=0;
        while(i<str.length()){
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));
            j++;

            String s = str.substring(j, j+len);
            lt.add(s);

            i = j+len;
        }
        return lt;
    }
}
