import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Katego extends JFrame {
    private JPanel panel;
    private JLabel numLabel;
    private JLabel diceLabel;
    private JTextField[] humanTextField;
    private JTextField[] computerTextField;
    private KategoButton enterButton;
    private JButton rollButton;
    private final int WINDOW_WIDTH = 200;
    private final int WINDOW_HEIGHT = 250;
    private int diceSum;
    private boolean enterMode;

    public Katego() {
        setTitle("Katego");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        buildPanel();
        add(panel);
        setVisible(true);
    }

    private void buildPanel() {
        humanTextField = new JTextField[5];
        computerTextField = new JTextField[5];
        panel = new JPanel();

        for (int i = 0; i < humanTextField.length; i++) {
            numLabel = new JLabel(String.valueOf(i + 1));
            humanTextField[i] = new JTextField(3);
            humanTextField[i].setEditable(false);
            computerTextField[i] = new JTextField(3);
            computerTextField[i].setEditable(false);
            enterButton = new KategoButton(i);
            enterButton.addActionListener(new EnterButtonListener());
            panel.add(numLabel);
            panel.add(humanTextField[i]);
            panel.add(computerTextField[i]);
            panel.add(enterButton);
        }
        diceLabel = new JLabel("It is your turn");
        panel.add(diceLabel);
        rollButton = new JButton("Roll");
        panel.add(rollButton);

        rollButton.addActionListener(new RollButtonListener());

        for (int i = 0; i < computerTextField.length; i++) {
            computerTextField[i].setText("");
        }
    }

    private class EnterButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if(enterMode == true) {
                KategoButton clicked = (KategoButton) (e.getSource());
                int value = clicked.getNum();

                if (humanTextField[value].getText().equals("")) {
                    humanTextField[value].setText("" + diceSum);
                    computerRoll(value);
                    enterMode = false;
                    if(isGameOver() == true){
                        int humanScore = 0;
                        int computerScore = 0;
                        for (int i = 0; i < humanTextField.length; i++) {
                            if(Integer.parseInt(humanTextField[i].getText()) > Integer.parseInt(computerTextField[i].getText())){
                                humanScore = humanScore + (i+ 1);
                            } else if(Integer.parseInt(humanTextField[i].getText()) < Integer.parseInt(computerTextField[i].getText())){
                                computerScore = computerScore + (i+1);
                            }
                        }
                        if(humanScore > computerScore) {
                            diceLabel.setText("You win: " + humanScore + "-" + computerScore);
                        } else if (computerScore > humanScore) {
                            diceLabel.setText("Computer wins: " + computerScore + "-" + humanScore);
                        } else {
                            diceLabel.setText("It is a tie: " + humanScore + "-" + computerScore);
                        }
                    }
                } else {
                    diceLabel.setText(diceLabel.getText() + "!");
                }
            } else {
                diceLabel.setText(diceLabel.getText() + "!");
            }
        }
    }

    private boolean isGameOver() {
        int count = 0;
        for (int i = 0; i < humanTextField.length; i++) {
            if(humanTextField[i].getText().equals("")){
                count++;
            }
        }
        if(count == 0){
            return true;
        } else {
            return false;
        }
    }

    private void computerRoll(int pos) {
        int dice1;
        int dice2;
        int diceTotal;

        dice1 = (int) (Math.random() * 6) + 1;
        dice2 = (int) (Math.random() * 6) + 1;
        diceTotal = dice1 + dice2;
        diceLabel.setText("Computer: " + dice1 + " + " + dice2 + " = " + diceTotal);

        int randomNum;
        boolean done = false;
        while(done == false) {
            randomNum = (int) (Math.random() * 5);
            if (computerTextField[randomNum].getText().equals("")) {
                computerTextField[randomNum].setText("" + diceTotal);
                done = true;
            } else {
                done = false;
            }
        }
    }

    private class RollButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if(enterMode == false && isGameOver() == false) {
                int dice1;
                int dice2;

                dice1 = (int) (Math.random() * 6) + 1;
                dice2 = (int) (Math.random() * 6) + 1;
                diceSum = dice1 + dice2;
                diceLabel.setText(dice1 + " + " + dice2 + " = " + diceSum);
                enterMode = true;
            } else {
                diceLabel.setText(diceLabel.getText() + "!");
            }
        }
    }
}
