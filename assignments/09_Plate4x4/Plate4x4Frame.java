import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Plate4x4Frame extends JFrame {
    private Color [] color = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
                              Color.CYAN, Color.BLUE, Color.MAGENTA, Color.PINK,
                              Color.WHITE, Color.LIGHT_GRAY, Color.GRAY, Color.DARK_GRAY,
                              Color.BLACK, new Color(128, 0, 128), new Color(0, 128, 128), new Color(165, 42, 42)};

    private JLabel [] label = new JLabel [16];
    private int pos = 0;   // 현재 선택된 칸 번호 (0~15)

    public Plate4x4Frame() {
        super("4x4 Color 프레임 - 한휘제 23013491");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.setLayout(new GridLayout(4, 4));

        for(int i=0; i<label.length; i++) {
            label[i] = new JLabel(Integer.toString(i));
            label[i].setOpaque(true);
            label[i].setBackground(color[i]);
            label[i].setHorizontalAlignment(JLabel.CENTER);
            c.add(label[i]);
        }

        // [추가 기능] 방향키로 선택 칸을 옮기고, 옮겨 간 칸의 색을 랜덤으로 바꿈
        c.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int row = pos / 4, col = pos % 4;   // 칸 번호 → 행, 열
                switch(e.getKeyCode()) {
                    case KeyEvent.VK_UP:    if(row > 0) row--; break;
                    case KeyEvent.VK_DOWN:  if(row < 3) row++; break;
                    case KeyEvent.VK_LEFT:  if(col > 0) col--; break;
                    case KeyEvent.VK_RIGHT: if(col < 3) col++; break;
                    default: return;                 // 방향키가 아니면 무시
                }
                label[pos].setBorder(null);          // 이전 칸 테두리 지우기
                pos = row * 4 + col;                 // 행, 열 → 칸 번호
                label[pos].setBackground(randomColor());
                label[pos].setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));
            }
        });

        // 창을 클릭하면 컨텐트팬이 다시 포커스를 가져옴 (방향키가 안 먹힐 때 대비)
        c.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                c.requestFocus();
            }
        });

        label[pos].setBorder(BorderFactory.createLineBorder(Color.BLACK, 4)); // 시작 칸 표시
        setSize(500, 500);
        setVisible(true);

        c.setFocusable(true);   // 키 입력을 받을 수 있게 설정
        c.requestFocus();       // 컨텐트팬에 포커스 주기
    }

    private Color randomColor() {
        int r = (int)(Math.random() * 256);   // 0~255
        int g = (int)(Math.random() * 256);
        int b = (int)(Math.random() * 256);
        return new Color(r, g, b);
    }

    public static void main(String[] args) {
        new Plate4x4Frame();
    }
}
