import java.util.Arrays;

public class Cifrario {
    private String cleaString;
    public final String symbols = "abcdefghijklmnopqrstuvwxyz0123456789.,;:!?\"'()-_[]{} ";

    public Cifrario() {
    }

    public String getCleaString() {
        return cleaString;
    }

    public void setCleaString(String cleaString) {
        this.cleaString = cleaString;
    }

    public String getSymbols() {
        return symbols;
    }

    public String ceasarCifr(int key){
        int k=key % 26;
        String s1="";
        String s=this.getCleaString().toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c==' '){
            }else{
                int conv = (int) c;
                conv=conv+k;
                c= (char) conv;
            }
            s1=s1+c;
        }
        return s1;
    }

    public String traspConKeyCifr(String key) {
        String s0 = getCleaString().replaceAll(" ", "");
        s0=s0.toLowerCase();
        int nc = key.length();
        int nr = (int) Math.ceil((double) s0.length() / nc);
        char[][] mat = new char[nr][nc];
        int ind = 0;
        for (int r = 0; r < nr; r++) {
            for (int c = 0; c < nc; c++) {
                if (ind < s0.length()) {
                    mat[r][c]=s0.charAt(ind);
                    ind++;
                } else {
                    mat[r][c]=' ';
                }
            }
        }
        char[] keyc = new char[nc];
        for (int i = 0; i < nc; i++) {
            keyc[i] = key.charAt(i);
        }
        char[] sortedKey = keyc.clone();
        Arrays.sort(sortedKey);
        int[] cord = new int[nc];
        boolean[] used = new boolean[nc];
        boolean ex;
        for (int i = 0; i < nc; i++) {
            ex = false;
            for (int j = 0; j < nc && !ex; j++) {
                if (!used[j] && keyc[j] == sortedKey[i]) {
                    cord[i] = j;
                    used[j] = true;
                    ex = true;
                }
            }
        }
        String res ="";
        for (int i = 0; i < nc; i++) {
            int col = cord[i];
            for (int r = 0; r < nr; r++) {
                res=res+(mat[r][col]);
            }
            res=res+" ";
        }
        return res;
    }

    public String[] analisis(){
        String s0 = this.getCleaString().toLowerCase();
        String[] perc = new String[symbols.length()];

        for (int i = 0; i < symbols.length(); i++) {
            char c = symbols.charAt(i);
            int count = 0;
            for (int j = 0; j < s0.length(); j++) {
                if (s0.charAt(j) == c) {
                    count++;
                }
            }
            perc[i] = String.format("%.2f%%", (100.0 * count / s0.length()));
        }

        return perc;
    }

    public String[] analisis(String str){
        String s0 = str;
        String[] perc = new String[symbols.length()];

        for (int i = 0; i < symbols.length(); i++) {
            char c = symbols.charAt(i);
            int count = 0;
            for (int j = 0; j < s0.length(); j++) {
                if (s0.charAt(j) == c) {
                    count++;
                }
            }
            perc[i] = String.format("%.2f%%", (100.0 * count / s0.length()));
        }

        return perc;
    }

}