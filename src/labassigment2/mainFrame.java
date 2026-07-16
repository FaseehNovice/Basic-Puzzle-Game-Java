/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package labassigment2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author FA25-BCS-019
 */
public class mainFrame extends JFrame implements ActionListener{
    
    public static final int BTN_WIDTH = 100;
    public static final int BTN_HEIGHT = 100;
    
    private JButton pieces[][];
    private Icon solution[][];
    private JLabel cover;
    private final String WIN_MESSAGE = "Congratulations! You Won the Game";
    
    
    public mainFrame(){
        
        this.setLayout(null);
        initButtons();
        shuffle();
        
        
    }
    
    private void initButtons(){
        pieces = new JButton[4][4];
        solution = new Icon[4][4];
        String rscPath = "src/labassigment2/cartoon_r";
        Icon img;
        
        for(int r = 0 ; r < 4 ; r++){
            pieces[r] = new JButton[4];
            solution[r] = new Icon[4];
            for(int c = 0; c < 4; c++){
                pieces[r][c] = new JButton();
                img = null;
                if(!(r == 3 && c == 3))
                    img =
                        new ImageIcon (
                            (new ImageIcon(rscPath + (r + 1) +"_c" + (c + 1) + ".jpg" ))
                                    .getImage().getScaledInstance(BTN_WIDTH, BTN_HEIGHT, 0)
                        );
                
                pieces[r][c].setIcon(img);
                solution[r][c] = img;
                
                pieces[r][c].setBounds( 100 + (c * BTN_HEIGHT) ,100 + (r * BTN_WIDTH), BTN_WIDTH, BTN_HEIGHT);
                this.add(pieces[r][c]);
                pieces[r][c].addActionListener(this);
            }
            
        }
        
       
    }
    
    public boolean canMoveTile(int r, int c){

        if(r > 0 && r < 3 && c > 0 && c < 3) 
            return (
                    pieces[r+1][c].getIcon() == null || pieces[r-1][c].getIcon() == null ||
                    pieces[r][c+1].getIcon() == null || pieces[r][c - 1].getIcon() == null
                    );
        
        else{
            if(r == 3){
                if(c == 0)
                    return (
                        pieces[r-1][c].getIcon() == null ||
                        pieces[r][c+1].getIcon() == null
                        );
                else if(c == 3)
                    return (
                        pieces[r-1][c].getIcon() == null ||
                        pieces[r][c - 1].getIcon() == null
                    );
                else
                    return (
                    pieces[r-1][c].getIcon() == null ||
                    pieces[r][c+1].getIcon() == null || pieces[r][c - 1].getIcon() == null
                    );
            }
         
            else if( r == 0){
                if(c == 0)
                    return (
                        pieces[r+1][c].getIcon() == null ||
                        pieces[r][c+1].getIcon() == null
                        );
                else if( c == 3)
                    return (
                        pieces[r+1][c].getIcon() == null ||
                        pieces[r][c - 1].getIcon() == null
                        );
                else
                    return (
                    pieces[r+1][c].getIcon() == null ||
                    pieces[r][c+1].getIcon() == null || pieces[r][c - 1].getIcon() == null
                    );
            }
            
            else if(c == 0)
                  return (
                    pieces[r+1][c].getIcon() == null || pieces[r-1][c].getIcon() == null ||
                    pieces[r][c+1].getIcon() == null
                    );
            else if(c == 3)
                  return (
                    pieces[r+1][c].getIcon() == null || pieces[r-1][c].getIcon() == null ||
                    pieces[r][c - 1].getIcon() == null
                    );
        }
        return false;
    }
    
    private void movePiece(int r, int c){
       
        for(int i = 0; i < pieces.length; i++){
            for(int j = 0 ; j < pieces[0].length ; j++){
                if(pieces[i][j].getIcon() == null){
                  pieces[i][j].setIcon(pieces[r][c].getIcon());
                  pieces[r][c].setIcon(null);
                  return;
                  
                }
            }
        }
    }
    
    private void shuffle(){
        Random rand = new Random();
        Icon temp;
        int r = 0;
        int c = 0;
        for(int i = 0 ; i < pieces.length ; i++){
            for(int j = 0 ; j < pieces[0].length ; j++){
                r = rand.nextInt(pieces.length);
                c = rand.nextInt(pieces.length);
                if(pieces[r][c].getIcon() == null || pieces[i][j].getIcon() == null)
                    break;
                temp = pieces[i][j].getIcon();
                pieces[i][j].setIcon(pieces[r][c].getIcon());
                pieces[r][c].setIcon(temp);
            }
        }
    }
    
    private boolean checkWin(){
        
        for(int i = 0 ; i < pieces.length; i++){
            for(int j = 0; j < pieces[0].length; j++){
                if(pieces[i][j].getIcon() != solution[i][j])
                    return false;
            }
        }
        
        return true;
        
    }
    
    private void handleWin(){
        
//        cover = new JLabel(WinCondition, SwingConstants.CENTER);
//        cover.setBounds(0,0,getWidth(),getHeight());
//        cover.setFont(new Font("Monospaced", Font.BOLD, 28));
//        cover.setHorizontalTextPosition(SwingConstants.CENTER);
//        cover.setVerticalTextPosition(SwingConstants.CENTER);
//        cover.setOpaque(true);
//        cover.setBackground(Color.BLACK);
//        cover.setForeground(Color.WHITE);
//        for(int i = 0 ; i < pieces.length ; i++){
//            for(int j = 0 ; j < pieces[0].length; j++){
//                pieces[i][j].removeActionListener(this);
//            }
//        }
//        
//        this.add(cover);
//        
//        getContentPane().setComponentZOrder(cover, 0);
//        
//        repaint();

        
        for(int i = 0 ; i < pieces.length ; i++){
            for(int j = 0 ; j < pieces[0].length; j++){
                pieces[i][j].removeActionListener(this);
            }
        }

        JOptionPane.showMessageDialog(this, WIN_MESSAGE);
        
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
     
        JButton temp = (JButton)e.getSource();
        
        
        //solvePuzzle();
        
        for(int i = 0 ; i < pieces.length ; i++){
            for(int j = 0 ; j <  pieces[0].length ; j++){
                if(temp == pieces[i][j] && canMoveTile(i, j)){
                    movePiece(i, j);
                }
            }
        }
        
        if(checkWin())
            handleWin();
        
    }
    
    // Just for testing :)
    private void solvePuzzle(){
        
        for(int i = 0 ; i < pieces.length ; i++){
            for(int j = 0 ; j < pieces[0].length ; j++){
                pieces[i][j].setIcon(solution[i][j]);
            }
        }
        
    }
    
}