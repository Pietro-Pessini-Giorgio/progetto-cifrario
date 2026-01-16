import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;

import java.awt.*;

public class Headpage extends JFrame{
    JPanel tpan,mpan,mp,mp1,mp2,mpan1,mpan2,mpan3,mpan4,mbp,mbpan,mbp1,mbpan1,mbpan2,bpan;
    JLabel lab,lab1,lab2,lab3,lab4;
    JTextField txt,txt1,txt2;
    JTextArea txta,txta1,txta2;
    JButton b;
    JCheckBox c1,c2,c3,c4,c5;

    public Headpage(Font f,Font f2,Font f3){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - 740) / 2;
        int y = (screenSize.height - 640) / 2;
        setLocation(x, y-60);
        List<Image> icons = new ArrayList<>();
        icons.add(Toolkit.getDefaultToolkit().getImage("image\\web-management (2).png"));
        icons.add(Toolkit.getDefaultToolkit().getImage("image\\web-management (1).png"));
        icons.add(Toolkit.getDefaultToolkit().getImage("image\\web-management.png"));
        setIconImages(icons);
        setTitle("cifratura-e-analisi-testuale-con-ceasar-e-trasposizione-con-chiave");
        JPanel backpanel = new JPanel() {
            private Image sfondo = new ImageIcon("image\\binary-code-seamless-pattern-vector-23814032.png").getImage();
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(sfondo, 0, 0, getWidth(), getHeight(), this);
                
            }
        };
        try {
            File musicPath = new File("music\\Castle vein.wav");
            if(musicPath.exists()){ 
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
                Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
                FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                gainControl.setValue(-25.0f);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }else{
                System.out.println("Couldn't find Music file");
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
        backpanel.setLayout(new BorderLayout());

        tpan = new JPanel();
        tpan.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lab = new JLabel("cifratura con analisi testuale");
        lab.setFont(f);
        lab.setForeground(Color.GREEN);
        lab.setOpaque(true);
        lab.setBackground(Color.RED);
        lab.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        tpan.setOpaque(false);
        tpan.setBackground(new Color(0, 0, 0, 0));
        tpan.add(lab);
        backpanel.add(tpan, BorderLayout.NORTH);

        mpan = new JPanel(new GridLayout(4, 1));
        mpan.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mpan.setOpaque(false);
        mpan.setBackground(new Color(0, 0, 0, 0));

        mp = new JPanel();
        mp.setOpaque(false);
        mp.setBackground(new Color(0, 0, 0, 0));
        mpan1= new JPanel();
        BoxLayout layout = new BoxLayout(mpan1, BoxLayout.Y_AXIS);
        mpan1.setLayout(layout);
        mpan1.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        lab1= new JLabel("frase da cifrare:");
        lab1.setFont(f2);
        lab1.setForeground(Color.GREEN);
        lab1.setOpaque(false);
        lab1.setAlignmentX(Component.CENTER_ALIGNMENT);
        txt = new JTextField(35);
        txt.setFont(f2);
        txt.setForeground(Color.GREEN);
        txt.setBackground(Color.DARK_GRAY);
        JPanel txtWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 1, 1));
        txtWrapper.setOpaque(false);
        txtWrapper.add(txt);
        mpan1.setOpaque(true);
        mpan1.setBackground(Color.RED);
        mpan1.add(lab1);
        mpan1.add(Box.createVerticalStrut(5));
        mpan1.add(txtWrapper);
        mp.add(mpan1);
        mpan.add(mp);

        mp1 = new JPanel();
        mp1.setOpaque(false);
        mp1.setBackground(new Color(0, 0, 0, 0));
        mpan2= new JPanel();
        layout = new BoxLayout(mpan2, BoxLayout.Y_AXIS);
        mpan2.setLayout(layout);
        mpan2.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        lab2= new JLabel("chiave per cifrario di cesare:");
        lab2.setFont(f2);
        lab2.setForeground(Color.GREEN);
        lab2.setOpaque(false);
        lab2.setAlignmentX(Component.CENTER_ALIGNMENT);
        SpinnerNumberModel md = new SpinnerNumberModel(1, 1, 999, 1);
        JSpinner sp = new JSpinner(md);
        sp.setFont(f2);
        sp.setForeground(Color.GREEN);
        sp.setBackground(Color.DARK_GRAY);
        JComponent ed = sp.getEditor();
        JSpinner.DefaultEditor spinnerEditor = (JSpinner.DefaultEditor) ed;
        JTextField textField = spinnerEditor.getTextField();
        textField.setFont(f2);
        textField.setForeground(Color.GREEN);
        textField.setBackground(Color.DARK_GRAY);
        textField.setCaretColor(Color.GREEN);
        JPanel txtWrapper1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 1, 1));
        txtWrapper1.setOpaque(false);
        txtWrapper1.add(sp);
        mpan2.setOpaque(true);
        mpan2.setBackground(Color.RED);
        mpan2.add(lab2);
        mpan2.add(Box.createVerticalStrut(5));
        mpan2.add(txtWrapper1);
        mp1.add(mpan2);
        
        mp2 = new JPanel();
        mp2.setOpaque(false);
        mp2.setBackground(new Color(0, 0, 0, 0));
        mpan3= new JPanel();
        layout = new BoxLayout(mpan3, BoxLayout.Y_AXIS);
        mpan3.setLayout(layout);
        mpan3.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        lab3= new JLabel("chiave per cifratura:");
        lab3.setFont(f2);
        lab3.setForeground(Color.GREEN);
        lab3.setOpaque(false);
        lab3.setAlignmentX(Component.CENTER_ALIGNMENT);
        txt1 = new JTextField(35);
        txt1.setFont(f2);
        txt1.setForeground(Color.GREEN);
        txt1.setBackground(Color.DARK_GRAY);
        JPanel txtWrapper2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 1, 1));
        txtWrapper2.setOpaque(false);
        txtWrapper2.add(txt1);
        mpan3.setOpaque(true);
        mpan3.setBackground(Color.RED);
        mpan3.add(lab3);
        mpan3.add(Box.createVerticalStrut(5));
        mpan3.add(txtWrapper2);
        mp2.add(mpan3);

        mpan4 =new JPanel(new FlowLayout(FlowLayout.CENTER, 1, 1));
        mpan4.setOpaque(false);
        mpan4.setBackground(new Color(0, 0, 0, 0));
        mpan4.add(mp1);
        mpan4.add(mp2);
        mpan.add(mpan4);

        mbp = new JPanel();
        mbp.setOpaque(false);
        mbp.setBackground(new Color(0, 0, 0, 0));
        mbpan= new JPanel();
        layout = new BoxLayout(mbpan, BoxLayout.Y_AXIS);
        mbpan.setLayout(layout);
        mbpan.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        mbpan.setBackground(Color.RED);
        lab4= new JLabel("chiave per cifratura per trasposizione:");
        lab4.setFont(f2);
        lab4.setForeground(Color.GREEN);
        lab4.setOpaque(false);
        lab4.setAlignmentX(Component.CENTER_ALIGNMENT);
        c1=new JCheckBox("plaintext",true);
        c1.setFont(f2);
        c1.setForeground(Color.GREEN);
        c1.setOpaque(false);
        c2=new JCheckBox("cesare");
        c2.setFont(f2);
        c2.setForeground(Color.GREEN);
        c2.setOpaque(false);
        c3=new JCheckBox("trasposizione con chiave");
        c3.setFont(f2);
        c3.setForeground(Color.GREEN);
        c3.setOpaque(false);
        c4=new JCheckBox("DES");
        c4.setFont(f2);
        c4.setForeground(Color.GREEN);
        c4.setOpaque(false);
        JPanel row1 = new JPanel();
        c5=new JCheckBox("AES");
        c5.setFont(f2);
        c5.setForeground(Color.GREEN);
        c5.setOpaque(false);
        row1.setOpaque(false);
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        row1.add(c1);
        row1.add(Box.createHorizontalStrut(10)); // spazio
        row1.add(c2);

        JPanel row2 = new JPanel();
        row2.setOpaque(false);
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));
        row2.add(c3);
        row2.add(Box.createHorizontalStrut(10));
        row2.add(c4);
        row2.add(Box.createHorizontalStrut(10));
        row2.add(c5);

        mbpan.add(lab4);
        mbpan.add(row1);
        mbpan.add(row2);
        mbp.add(mbpan);

        mpan.add(mbp);

        mbp1 = new JPanel();
        mbp1.setOpaque(false);
        mbp1.setBackground(new Color(0, 0, 0, 0));
        mbpan2= new JPanel();
        layout = new BoxLayout(mbpan2, BoxLayout.Y_AXIS);
        mbpan2.setLayout(layout);
        mbpan2.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        txta2 = new JTextArea("ultima analisi tesuale frase criptata e non:\n",7, 68);
        txta2.setEditable(false);
        txta2.setFont(f3);
        txta2.setForeground(Color.GREEN);
        txta2.setBackground(Color.DARK_GRAY);
        JScrollPane scrollPane2 = new JScrollPane(txta2);
        scrollPane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        mbpan2.setOpaque(true);
        mbpan2.setBackground(Color.RED);
        mbpan2.add(scrollPane2);
        mbp1.add(mbpan2);

        mpan.add(mbp1);

        backpanel.add(mpan, BorderLayout.CENTER);

        bpan=new JPanel();
        bpan.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        b=new JButton("calcola");
        b.setForeground(Color.GREEN);
        b.setFont(f2);
        b.setMinimumSize(new Dimension(100, 50));
        b.setMaximumSize(new Dimension(100, 50));
        b.setPreferredSize(new Dimension(100, 50));
        b.setOpaque(true);
        b.setBackground(Color.RED);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 5),BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s,s2,sres="";
                String[] n = null,n1 = null,n2 = null,n3 = null;
                int s1;
                int[] on = new int[4];
                Cifrario c=new Cifrario();
                DES ci1=new DES();
                int ks = 256;
                SecretKey secretKey;
                int ksver = ks / 8;
                
                txta2.setText("ultima analisi tesuale frase criptata e non:\n");
                //plaintext
                s=txt.getText();
                s1=(Integer) sp.getValue();
                s1=Math.abs(s1);
                //chiave da usare
                s2=txt1.getText();
                c.setCleaString(s);
                sres=sres+txta2.getText();
                
                if(c1.isSelected()==true){
                    on[0]=1;
                }else{
                    on[0]=0;
                }
                if(c2.isSelected()==true){
                    on[1]=1;
                }else{
                    on[1]=0;
                }
                if(c3.isSelected()==true){
                    on[2]=1;
                }else{
                    on[2]=0;
                }
                if(c4.isSelected()==true){
                    on[3]=1;
                }else{
                    on[3]=0;
                }
                for (int i = 0; i < on.length; i++) {
                    if(on[i]==1){
                        switch (i) {
                            case 0:
                                sres=sres+"plantext:\t";
                                n=c.analisis();
                            break;
                            case 1:
                                sres=sres+"cesare:\t\t";
                                n1=c.analisis(c.ceasarCifr(s1));
                            break;
                            case 2:
                                sres=sres+"trasp:\t\t";
                                n2=c.analisis(c.traspConKeyCifr(s2));
                            break;
                            case 3:
                                sres=sres+"DES:\t";
                                n3=c.analisis(ci1.binToStr(ci1.encrypt(s2, ci1.StrToBin(c.getCleaString()))));
                            break;
                            default:
                            break;
                        }
                    }else{
                    }
                }
                sres=sres+"\n";
                for (int i = 0; i < c.symbols.length(); i++){
                    if(n!=null){
                        sres=sres+c.symbols.charAt(i)+": "+n[i]+"\t";
                    }else{
                    }
                    if(n1!=null){
                        sres=sres+c.symbols.charAt(i)+": "+n1[i]+"\t";
                    }else{
                    }
                    if(n2!=null){
                        sres=sres+c.symbols.charAt(i)+": "+n2[i]+"\t";
                    }else{
                    }
                    if(n3!=null){
                        sres=sres+c.symbols.charAt(i)+": "+n3[i]+"\t";
                    }else{
                    }
                    sres=sres+"\n";
                }
                txta2.setText(sres);
            }
        });
        bpan.setOpaque(false);
        bpan.setBackground(new Color(0, 0, 0, 0));
        bpan.add(b);
        backpanel.add(bpan, BorderLayout.SOUTH);

        setContentPane(backpanel);
        setSize(740, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
