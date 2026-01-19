import javax.swing.*;

public class KategoButton extends JButton {
    private int num;

    public KategoButton(int i){
        super("Enter");
        num = i;
    }

    public int getNum(){
        return num;
    }
}
