import java.io.IOException;
import java.io.InputStream;
import java.awt.Font;
import java.awt.FontFormatException;

public class Main {
    public static void main(String[] args) {
        Cifrario c = new Cifrario();
        Font sizedFont,sizedFont2,sizedFont3;
        try {
            InputStream is = Main.class.getResourceAsStream("VT323\\VT323-Regular.ttf");
            Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is);
            sizedFont = pixelFont.deriveFont(28f);
            sizedFont2 = pixelFont.deriveFont(21f);
            sizedFont3 = pixelFont.deriveFont(15f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            sizedFont = new Font(Font.MONOSPACED, Font.PLAIN, 25);
            sizedFont2 = new Font(Font.MONOSPACED, Font.PLAIN, 18);
            sizedFont3 = new Font(Font.MONOSPACED, Font.PLAIN, 15);
        }
        Headpage h = new Headpage(sizedFont, sizedFont2, sizedFont3);
        String s="aaa bbb ccc";
        c.setCleaString(s);
        System.out.println(c.traspConKeyCifr("cba"));
        String[] n = c.analisis();
        for (int i = 0; i < c.symbols.length(); i++){
            System.out.println(c.symbols.charAt(i)+": "+n[i]);
        }
    }
}
