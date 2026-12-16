import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame{
    public BlockMovingByKeyFrame() {
        super("상하좌우 키로 블록 이동 - 한휘제 23013491"); // 제목과 제출자 이름 쓰기
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.add(new JLabel("상하좌우 키로 블록을 이동시킬 수 있습니다. (한휘제)"), BorderLayout.NORTH);
        MyPanel gridPanel = new MyPanel();
        c.add(gridPanel, BorderLayout.CENTER);
        setVisible(true);

        gridPanel.setFocusable(true);
        gridPanel.requestFocus();
    }

    static class MyPanel extends JPanel {
        private final static int ROWS = 5, COLS = 5; // 5x5 그리드
        private JLabel labels [][] = new JLabel [ROWS][COLS];
                                                     // 각 그리드 셀에 배치된 JLabel 컴포넌트
        private int curCol = 2 , curRow = 2 ; // 현재 선택된 블록의 위치
        private final static Color BLOCKCOLOR = Color.BLUE ; // 선택된 블록의 배경색
        private final static Color LINECOLOR = Color.PINK ;
                                                // 그리드 선을 표현할 색, 이 패널의 배경색
        private final static Color BASECOLOR = Color.WHITE ; // 선택 안 된 블록들의 배경색
        private final static Color TRAILCOLOR = new Color(173, 216, 230); // [추가 기능 1] 지나간 칸의 색 (연한 하늘색)

        public MyPanel() {
            setLayout(new GridLayout( ROWS, COLS, 1, 1 ));  // 상하 좌우 셀의 간격 1픽셀
            setBackground(LINECOLOR); // 배경색을 입히고, 블록을 출력되면
                                      // 배경색이 1픽셀만 보이게 되어, 그리드 선처럼 보이게 됨
            for(int i=0; i<labels.length; i++) {
                for(int j=0; j<labels[i].length; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true); // 배경색 불투명
                    labels[i][j].setBackground(BASECOLOR);
                    add( labels[i][j] );
                }
            }

            labels[curRow][curCol].setBackground(BLOCKCOLOR);
                                                 // 현재 선택된 셀(블록)에 배경색 칠함

            // key 이벤트 리스너
            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();
                    int prevRow = curRow, prevCol = curCol; // [추가 기능 1] 이동 전 위치 기억
                    switch(key) {
                        case KeyEvent.VK_LEFT:
                            if(curCol == 0)  // 맨 왼쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol--;
                            break;
                        case KeyEvent.VK_RIGHT:
                            if(curCol == COLS - 1) // 맨 오른쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol++;
                            break;
                        case KeyEvent.VK_UP:
                            if(curRow == 0)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow--;
                            break;
                        case KeyEvent.VK_DOWN:
                            if(curRow == ROWS - 1)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow++;
                            break;
                        case KeyEvent.VK_SPACE: // [추가 기능 1] 스페이스 키: 지나간 자국 모두 지우기
                            for(int i=0; i<ROWS; i++)
                                for(int j=0; j<COLS; j++)
                                    labels[i][j].setBackground(BASECOLOR);
                            break;
                        default:
                            return;
                    }
                    // [추가 기능 1] 블록이 실제로 이동했으면 이전 칸에 지나간 자국 남기기
                    if(prevRow != curRow || prevCol != curCol)
                        labels[prevRow][prevCol].setBackground(TRAILCOLOR);
                    labels[curRow][curCol].setBackground(BLOCKCOLOR);
                    ((Component)e.getSource()).repaint(); // 블록의 배경색에 변화가 발생하였기
                                                          // 때문에 다시 그리기 호출
                }
            });

            // [추가 기능 2] 마우스로 클릭한 칸으로 블록 순간이동
            this.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    requestFocus(); // 클릭하면 패널이 다시 포커스를 가져옴 (방향키가 안 먹힐 때 대비)
                    Component target = getComponentAt(e.getX(), e.getY()); // 클릭한 위치의 컴포넌트
                    for(int i=0; i<ROWS; i++) {
                        for(int j=0; j<COLS; j++) {
                            if(labels[i][j] == target && (i != curRow || j != curCol)) {
                                labels[curRow][curCol].setBackground(TRAILCOLOR); // 떠난 칸에 자국
                                curRow = i;  curCol = j;                          // 클릭한 칸으로 이동
                                labels[curRow][curCol].setBackground(BLOCKCOLOR);
                                repaint();
                                return;
                            }
                        }
                    }
                }
            });
        }

        private int getArrayIndex(int x, int y) {
            return COLS*y + x;
        }
    }

    public static void main(String[] args) {
        new BlockMovingByKeyFrame();
    }
}
