import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockCreationAndDraggingFrame extends JFrame {
    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치 - 한휘제 23013491");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);
        setVisible(true);
        contentPane.setFocusable(true);
        contentPane.requestFocus();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();

        public MyPanel() {
            setLayout(null);
            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    // [추가 기능 2] c 키를 누르면 블록 전체 삭제
                    if(e.getKeyChar() == 'c') {
                        MyPanel.this.removeAll();  // 패널의 모든 레이블 제거
                        MyPanel.this.repaint();    // 패널 다시 그리기
                        return;
                    }
                    if(e.getKeyChar() != 'm') // m이 아닌 다른 키가 눌러진 경우
                        return;
                    // m 키가 눌러진 경우, 레이블을 하나 생성하고 배경색을 랜덤하게 선택하여 패널에 부착
                    // 레이블에는 마우스 리스너와 마우스모션 리스너 부착
                    JLabel la = new JLabel();     // 라벨 la를 생성한다.
                    la.setSize(80, 80);           // 라벨 la 크기를 (80, 80)으로 설정한다.
                    la.setLocation(100, 100);     // 라벨 la 생성 위치를 (100, 100)으로 설정한다.
                    la.setOpaque(true);           // 라벨 la를 불투명하게 한다.
                    int r = (int)(Math.random()*256);
                    int g = (int)(Math.random()*256);
                    int b = (int)(Math.random()*256);
                    la.setBackground(new Color(r,g,b));
                    la.addMouseListener(ml);       // 라벨 la에 마우스 리스너를 단다.
                    la.addMouseMotionListener(ml); // 라벨 la에 모션 리스너를 단다.
                    MyPanel.this.add(la, 0);       // 현재 패널에 레이블 부착 (새 블록을 맨 앞에)
                    MyPanel.this.repaint();        // 패널 다시 그리기
                }
            });

            // 패널 빈 곳을 클릭하면 포커스를 다시 가져옴 (m 키가 안 먹힐 때 대비)
            this.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    requestFocus();
                }
            });
        }

        class MyMouse extends MouseAdapter { // 마우스 리스너
            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                pressedP = e.getPoint(); // 마우스가 눌러진 위치 저장
                MyPanel.this.requestFocus(); // 블록을 눌러도 키 입력은 패널이 받도록
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point draggedP = e.getPoint();
                int distX = draggedP.x - pressedP.x; // 마우스 드래그된 거리 x
                int distY = draggedP.y - pressedP.y; // 마우스 드래그된 거리 y
                JLabel la = (JLabel)e.getSource();   // 마우스가 드래그된 JLabel 컴포넌트
                la.setLocation(la.getX() + distX, la.getY() + distY);
                                                     // 마우스가 드래그되는 거리만큼 la 이동
            }

            // [추가 기능 1] 블록을 더블클릭하면 삭제
            @Override
            public void mouseClicked(MouseEvent e) {
                if(e.getClickCount() == 2) {
                    JLabel la = (JLabel)e.getSource();
                    MyPanel.this.remove(la);   // 패널에서 레이블 제거
                    MyPanel.this.repaint();    // 패널 다시 그리기
                }
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}
