class Solution {
    public String longestDiverseString(int a, int b, int c) {
        int ca=0,
            cb=0,
            cc=0;
            StringBuilder sb= new StringBuilder();
        while(true){
            if(a>0 && (
                a>=b && a>=c && ca<2 ||
                a>=b && a<c && cc==2 ||
                a<b && a>=c && cb==2
            )){
                sb.append('a');
                ca+=1;
                cb=0;
                cc=0;
                a-=1;
            }
            else if(b>0 && (
                b>=a && b>=c && cb<2 ||
                b>=a && b<c && cc==2 ||
                b<a && b>=c && ca==2
            )){
                sb.append('b');
                cb+=1;
                ca=0;
                cc=0;
                b-=1;
                }
            else if(c>0 && (
                c>=b && c>=a && cc<2 ||
                c>=b && c<a && ca==2 ||
                c>a && c<=b && cb==2
            )){
                sb.append('c');
                cc+=1;
                cb=0;
                ca=0;
                c-=1;
            }
            else{
                break;
            }
        }
        return sb.toString();
    }
}