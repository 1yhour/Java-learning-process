import java.awt.Frame;
import java.awt.TextField;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

class MyMouseDemo extends Frame implements WindowListener, MouseListener {
    TextField tf;

    MyMouseDemo(){
        tf = new TextField();
        tf.setBounds(60,50,170,20);
        add(tf);
        addWindowListener(this);
        addMouseListener(this);
        setSize(300,300);
        setLayout(null);
        setVisible(true);
    }

    // MouseListener methods
    @Override
    public void mouseClicked(MouseEvent e) {
        tf.setText("Mouse Clicked at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        tf.setText("Mouse Pressed at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        tf.setText("Mouse Released at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        tf.setText("Mouse Entered");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        tf.setText("Mouse Exited");
    }

    // WindowListener methods
    @Override
    public void windowOpened(WindowEvent e) {}

    @Override
    public void windowClosing(WindowEvent e) {
        dispose();
        System.exit(0);
    }

    @Override
    public void windowClosed(WindowEvent e) {}

    @Override
    public void windowIconified(WindowEvent e) {}

    @Override
    public void windowDeiconified(WindowEvent e) {}

    @Override
    public void windowActivated(WindowEvent e) {}

    @Override
    public void windowDeactivated(WindowEvent e) {}
}

public class MyMouseDem {
    public static void main(String[] args) {
        new MyMouseDemo();
    }
}

