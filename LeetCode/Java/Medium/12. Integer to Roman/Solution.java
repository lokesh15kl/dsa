class Solution {
    public String intToRoman(int num) {
        String h = Integer.toString(num);
        String[] s = {"I","II","III","IV","V","VI","VII","VIII","IX","X"};
        String[] ss = {"X","XX","XXX","XL","L","LX","LXX","LXXX","XC"};
        String[] sss = {"C","CC","CCC","CD","D","DC","DCC","DCCC","CM"};
        String[] ssss = {"M","MM","MMM"};
        if(h.length()==1){
            return s[num-1];
        }
        if(h.length()==2){
            int a = h.charAt(0)-'0';
            int b = h.charAt(1)-'0';
            if(b==0){
                return ss[a-1];
            }
            return ss[a-1]+s[b-1];
        }
        if(h.length()==3){
            int p = h.charAt(0)-'0';
            int q = h.charAt(1)-'0';
            int r = h.charAt(2)-'0';
            if(q==0 && r==0){
                return sss[p-1];
            }
            else if(r==0 && q!=0){
                return sss[p-1]+ss[q-1];
            }else if(q==0 && r!=0){
                return sss[p-1]+s[r-1];
            }
            else{
                return sss[p-1]+ss[q-1]+s[r-1];
            }
        }
        else{
            int x = h.charAt(0)-'0';
            int y = h.charAt(1)-'0';
            int z = h.charAt(2)-'0';
            int v = h.charAt(3)-'0';

            if(y==0 && z==0 && v==0){
                return ssss[x-1];
            }
            if(y!=0 && z==0 && v==0){
                return ssss[x-1]+sss[y-1];
            }
            if(y!=0 && z!=0 && v==0){
                return ssss[x-1]+sss[y-1]+ss[z-1];
            }
            if(y!=0 && z!=0 && v!=0){
                return ssss[x-1]+sss[y-1]+ss[z-1]+s[v-1];
            }
            if(y==0 && z!=0 && v!=0){
                return ssss[x-1]+ss[z-1]+s[v-1];
            }
            if(y!=0 && z==0 && v!=0){
                return ssss[x-1]+sss[y-1]+s[v-1];
            }
            if(y==0 && z==0 && v!=0){
                return ssss[x-1]+s[v-1];
            }
            if(y==0 && z!=0 && v==0){
                return ssss[x-1]+ss[z-1];
            }
        }
        return "";
    }
}