class Solution {
    public List<String> ambiguousCoordinates(String s) {
        s=s.substring(1,s.length()-1);
        List<String>list=new ArrayList<>();
        for(int i=1;i<s.length();i++){
            String left=s.substring(0,i);
            String right=s.substring(i);
            List<String>first=generate(left);
            List<String>second=generate(right);
            for(String a:first){
                for(String b:second){
                    list.add("(" + a + ", " + b + ")");
                }

            }
        }
        return list;
        
    }

        public List<String> generate(String s) {

        List<String> list = new ArrayList<>();

        if (s.length() == 1 || s.charAt(0) != '0') {
            list.add(s);
        }

        for (int i = 1; i < s.length(); i++) {

            String left = s.substring(0, i);
            String right = s.substring(i);

            if ((left.length() == 1 || left.charAt(0) != '0')
                    && right.charAt(right.length() - 1) != '0') {

                list.add(left + "." + right);
            }
        }

        return list;
    }
}