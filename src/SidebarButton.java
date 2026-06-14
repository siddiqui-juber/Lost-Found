import javax.swing.*;
import java.awt.*;

public class SidebarButton extends JButton {
    private boolean selected = false;
    private Color hoverBg = new Color(52, 73, 94);
    private Color selectedBg = new Color(41, 128, 185);

    public SidebarButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setHorizontalAlignment(SwingConstants.LEFT);
        setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        setMaximumSize(new Dimension(250, 45));
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (selected) {
            g2.setColor(selectedBg);
            g2.fillRect(0, 0, getWidth(), getHeight());
        } else if (getModel().isRollover()) {
            g2.setColor(hoverBg);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
        
        g2.dispose();
        super.paintComponent(g);
    }
}
