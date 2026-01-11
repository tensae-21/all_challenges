
package applets;
  import java.applet.Applet;
import java.awt.*;
import java.lang.Thread;
public class BouncingTextApplet extends Applet implements Runnable{
    
    private int x = 0;        // x position
    private int y = 50;       // y position
    private int dx = 5;       // horizontal speed
    private int dy = 5;       // vertical speed
    private String message = "Tensae Terefe";
    private Thread thread;
    private boolean running = false;
    private Color textColor = Color.RED;
    //private Random random = new Random();

    public void init() {
        setSize(500, 300);
        setBackground(Color.BLACK);
    }

    public void start() {
        if (thread == null || !running) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    public void stop() {
        running = false;
        thread = null;
    }

    public void run() {
        while (running) {
            x += dx;
            y += dy;

            // Get text width and height for boundary checks
            Font font = new Font("Serif", Font.BOLD | Font.ITALIC, 28);
            FontMetrics fm = getFontMetrics(font);
            int textWidth = fm.stringWidth(message);
            int textHeight = fm.getAscent();

            // Bounce on horizontal edges
            if (x < 0 || x + textWidth > getWidth()) {
                dx = -dx;
                changeColor();
            }

            // Bounce on vertical edges
            if (y < textHeight || y > getHeight()) {
                dy = -dy;
                changeColor();
            }

            repaint();

            try {
                Thread.sleep(30); // smooth animation
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    // Change text to a new random color
    private void changeColor() {
       // textColor = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    public void paint(Graphics g) {
        Font font = new Font("Serif", Font.BOLD | Font.ITALIC, 28);
        g.setFont(font);
        g.setColor(textColor);
        g.drawString(message, x, y);
    }
}
