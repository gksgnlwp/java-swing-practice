import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money Changer - 한휘제 23013491");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());

        setSize(300,300);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int [] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1}; // 환산할 돈의 종류
        private String [] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"}; // 환산할 돈의 이름. 레이블로 출력됨
        private JTextField source; // 사용자로부터 금액이 입력될 텍스트 필드
        private JTextField [] tf = new JTextField [8]; // 환산된 돈의 개수가 출력될 텍스트필드
        private JCheckBox [] cb = new JCheckBox [8];   // [추가 기능 3] 화폐별 사용 여부 체크박스
        private JLabel rest;                           // [추가 기능 3] 나누지 못한 금액 출력 레이블

        public MyPanel() {
            setBackground(Color.YELLOW); // 패널의 배경색 설정 (노란색 혹은 각자 원하는 색)
            setLayout(null); // 패널의 배치관리자 제거

            // 금액 레이블
            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la);  // 레이블 la를 패널에 추가하기

            // 금액을 입력하는 JTextField
            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(100, 20);
            add(source);

            // 계산 버튼
            JButton calcBtn = new JButton("계산");
            calcBtn.setSize(70, 20);
            calcBtn.setLocation(210, 20);
            add(calcBtn);

            // [추가 기능 3] 체크박스를 켜고 끌 때 실행될 Item 리스너 (모든 체크박스가 공유)
            ItemListener checkListener = new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    for(int j=0; j<cb.length; j++)
                        tf[j].setEnabled(cb[j].isSelected()); // 체크 해제된 화폐의 칸은 흐리게
                    if(source.getText().length() != 0)
                        calcBtn.doClick();                     // 입력된 금액이 있으면 바로 다시 계산
                }
            };

            // 계산된 액수별 돈의 갯수
            for(int i=0; i<text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 50+i*20);
                add(la);
                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 50+i*20);
                add(tf[i]);

                // [추가 기능 3] 결과 칸 오른쪽에 사용 여부 체크박스 (처음에는 모두 선택)
                cb[i] = new JCheckBox("", true);
                cb[i].setOpaque(false);           // 패널의 노란 배경이 보이도록
                cb[i].setToolTipText(text[i] + " 사용");
                cb[i].setSize(24, 20);
                cb[i].setLocation(195, 50+i*20);
                cb[i].addItemListener(checkListener);
                add(cb[i]);
            }

            // [추가 기능 3] 선택한 화폐로 나누지 못하고 남은 금액을 보여줄 레이블
            rest = new JLabel("");
            rest.setForeground(Color.RED);
            rest.setSize(240, 20);
            rest.setLocation(40, 215);
            add(rest);

            // 계산 버튼의 Action 리스너
            calcBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = source.getText(); // 텍스트 필드 source에 입력된 금액 문자열 가지고 오기
                    if(str.length() == 0) return; // 입력된 금액이 없음

                    // [추가 기능 2] 숫자가 아니거나 음수이면 경고 창을 띄우고 계산하지 않음
                    int money;
                    try {
                        money = Integer.parseInt(str.trim()); // 입력된 금액 문자열 str을 정수로 변환
                    } catch(NumberFormatException ex) {      // 정수로 바꿀 수 없는 경우
                        String msg;
                        if(str.trim().matches("\\d+"))         // 숫자로만 되어 있는데 실패 → int 범위 초과
                            msg = "금액이 너무 큽니다.\n" + String.format("%,d", Integer.MAX_VALUE) + "원 이하로 입력하세요.";
                        else if(str.trim().matches("-\\d+"))   // 아주 작은 음수
                            msg = "음수 금액은 교환할 수 없습니다.";
                        else                                    // "abc", "12.5" 등
                            msg = "0 이상의 정수 금액을 입력하세요.";
                        JOptionPane.showMessageDialog(MyPanel.this, msg, "입력 오류", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    if(money < 0) {
                        JOptionPane.showMessageDialog(MyPanel.this, "음수 금액은 교환할 수 없습니다.",
                                                      "입력 오류", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    int res;
                    for(int i=0; i<unit.length; i++) {
                        if(!cb[i].isSelected()) {   // [추가 기능 3] 체크 해제된 화폐는 사용하지 않음
                            tf[i].setText("-");
                            continue;
                        }
                        res = money/unit[i]; // unit[i]의 개수 계산
                        tf[i].setText( Integer.toString(res) ); // 정수 res를 문자열로 바꾸기
                        if(res > 0)
                            money = money%unit[i]; // money 갱신
                    }
                    // [추가 기능 3] 선택한 화폐로 나누고 남은 금액이 있으면 표시
                    if(money > 0) rest.setText("나누지 못한 금액: " + money + "원");
                    else rest.setText("");
                }
            });

            // [추가 기능 1] 금액 입력 후 Enter 키를 누르면 계산 버튼을 누른 것과 같이 동작
            source.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    calcBtn.doClick(); // 계산 버튼을 클릭한 것처럼 처리
                }
            });
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}
