/**Traffic Light Project
*@author Guadalupe Inamagua Morocho
*@version Fall 2025
*CSCI 1130
*/
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class Main extends JFrame implements ActionListener {
    Image img;
    private final int DISPLAY_WIDTH =600;
    private final int DISPLAY_HEIGHT =DISPLAY_WIDTH;
    private int circleSize =DISPLAY_WIDTH/5;
    private JPanel guiPanel;
    private JLabel label;
    private DisplayPanel display;
    private JButton red, yellow, green;
    private boolean isRed, isYellow, isGreen;
    private Color c;

    public static void main(String []args){
        Main frame=new Main();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setUpGUI();
        frame.pack();
        frame.setVisible(true);
    }
     public void loadImage(){
        String path ="files/street.jpg";
 
        File file = new File(path);
        try {
            img = ImageIO.read(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setUpGUI(){
        loadImage();
        label = new JLabel("Traffic Light");
        display=new DisplayPanel();
        guiPanel=new JPanel(new FlowLayout());
        red =new JButton("STOP");
        red.addActionListener(this);
        yellow =new JButton("SLOW");
        yellow.addActionListener(this);
        green =new JButton("GO");
        green.addActionListener(this);

        guiPanel.add(red);
        guiPanel.add(yellow);
        guiPanel.add(green);
       
        add(guiPanel, BorderLayout.SOUTH);
        add(display, BorderLayout.CENTER);
        add(label, BorderLayout.NORTH);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==red){
            isRed=true;
            isYellow=false;
            isGreen=false;
        }
        else if(e.getSource()==yellow){
            isRed=false;
            isYellow=true;
            isGreen=false;
        }
        else if(e.getSource()==green){
            isRed=false;
            isYellow=false;
            isGreen=true;
        }
        
        display.repaint();
    }

    class DisplayPanel extends JPanel {
        DisplayPanel(){
            setPreferredSize(new Dimension(DISPLAY_WIDTH, DISPLAY_HEIGHT));
            this.setBackground(Color.WHITE);
        }
        public void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2d=(Graphics2D)g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.drawImage(img, 0, 0, this);

            if(isRed){
                c=Color.RED;
            }
            else if(isYellow){
                c=Color.YELLOW;
            }
            else if(isGreen){
                c=Color.GREEN;
            }
           
            //rectangle
            g2d.setColor(new Color(255,204,0));
            g2d.fillRect(DISPLAY_WIDTH/2 - circleSize/2 - 40, DISPLAY_HEIGHT/2 - circleSize/2 - 160, circleSize + 80, circleSize * 3 + 80);

            //DARKER COLORS
            //red
            g2d.setColor(new Color(139,0,0));
            g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2 - 150, circleSize, circleSize);
           
            //yellow
            g2d.setColor(new Color(155,135,12));
            g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2, circleSize, circleSize);
           
            //green
            g2d.setColor(new Color(0,100,0));
            g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2 + 150, circleSize, circleSize);






            //LIGHTER COLORS
            g2d.setColor(c);
            if(isRed) {
               g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2 - 150, circleSize, circleSize);
            }
            else if(isYellow){
                g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2,DISPLAY_HEIGHT/2 - circleSize/2, circleSize, circleSize);
            }
            else if(isGreen){
                g2d.fillOval(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2 + 150, circleSize, circleSize);
            }

            //arcs
            g2d.setColor(new Color(218,165,32));
            g2d.setStroke(new BasicStroke(7));//makes arc thicker
            g2d.drawArc(DISPLAY_WIDTH/2 - circleSize/2 , DISPLAY_HEIGHT/2 - circleSize/2 - 150, circleSize, circleSize,0,180);
            g2d.drawArc(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2, circleSize, circleSize,0,180);
            g2d.drawArc(DISPLAY_WIDTH/2 - circleSize/2, DISPLAY_HEIGHT/2 - circleSize/2 + 150, circleSize, circleSize,0,180);
            

            
           
            
    

            
            }
        }
    }


