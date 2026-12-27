/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
*/

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Hashtable;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author david
 */
public class pathSeeker {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception{

        JFrame inputFrame = new JFrame();
        int widthInput=0, heightInput=0;
        int validateWidth = 0, validateHeight = 0;
        
        //Input and validate width and height
        while(validateWidth == 0){
            String s = (String)JOptionPane.showInputDialog(inputFrame,"Please input width");
            if(s!=null){
                try{
                    widthInput = Integer.parseInt(s);
                    validateWidth = 1;
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(inputFrame, "Please input an integer");
                }
            }
        }
        
        while(validateHeight == 0){
            String s = (String)JOptionPane.showInputDialog(inputFrame,"Please input height");
            if(s!=null){
                try{
                    heightInput = Integer.parseInt(s);
                    validateHeight = 1;
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(inputFrame, "Please input an integer");
                }
            }
        }
        
        //Declared final for drawing pixels
        final int width = widthInput;
        final int height = heightInput;
        
        
        
        
 
        
        
        Hashtable<String, Integer> barrierHash = new Hashtable<String, Integer>();

        
        //Set up for the frame
        JFrame f = new JFrame();
        f.setSize(width*35+100, height*35);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);
        f.setTitle("BFS Path Finder");
        
        //JPanel[][] - to store all the JPanels for path finding
        JPanel[][] PanelArr = new JPanel[height][width];
        JLabel[][] LabelArr = new JLabel[height][width];
        int[][] clickedArr = new int[height][width];
        
        String[] startEndArr = new String[2];
        startEndArr[0] = startEndArr[1] = "";
        
        
        //Board setup
        for(int i = 0;i<height;i++){
            for(int j = 0;j<width;j++){
                
                PanelArr[i][j] = new JPanel();
                LabelArr[i][j] = new JLabel();
                
                PanelArr[i][j].setBounds(j*30, i*30+5, 30, 30);
                PanelArr[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                PanelArr[i][j].setVisible(true);
                LabelArr[i][j].setVisible(false);
                PanelArr[i][j].setBackground(Color.white);
                final int  iFinal = i;
                final int  jFinal = j;
                
                PanelArr[i][j].addMouseListener(new MouseListener(){
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        
                    }
                    
                    //Assign label for start and end pixels in map
                    //label == 2 indicates the beginning pixel
                    //label == 3 indicates the destination pixel
               
                    @Override
                    public void mousePressed(MouseEvent e) {
                       if(LabelArr[iFinal][jFinal].getText().compareTo("2")==0){
                           startEndArr[0] = "";
                       }
                       if(LabelArr[iFinal][jFinal].getText().compareTo("3")==0){
                           startEndArr[1] = "";
                       }
                    }

                    @Override
                    //Paint colour for each pixel in map
                    //If label == -2, it is a wall and therefore cannot be traversed. Painted gray
                    //If label == 2, it is the start pixel where the tracing begins. Painted red
                    //If label == 3, it is the destination pixel where the tracing ends. Painted yellow 
                    //If label == -3, it is an invalid pixel. Painted black
                    //If label == 3, it is a vacant pixel. Painted white
                    public void mouseReleased(MouseEvent e) {
                        clickedArr[iFinal][jFinal] += 1;
                       if(clickedArr[iFinal][jFinal]%4==1){
                           PanelArr[iFinal][jFinal].setBackground(Color.gray);
                           LabelArr[iFinal][jFinal].setText("-2");
                          
                           barrierHash.put(iFinal+","+jFinal,1);
                       }
                       
                       if(clickedArr[iFinal][jFinal]%4==2){
                           if(startEndArr[0].compareTo("")!=0){
                                PanelArr[iFinal][jFinal].setBackground(Color.black);
                                LabelArr[iFinal][jFinal].setText("-3");
                           }
                           else{
                                PanelArr[iFinal][jFinal].setBackground(Color.red);
                                startEndArr[0] = iFinal+" "+jFinal;
                                LabelArr[iFinal][jFinal].setText("2");
                           }
                           
                           
                           barrierHash.put(iFinal+","+jFinal,2);
                       }
                       if(clickedArr[iFinal][jFinal]%4==3){
                           if(startEndArr[1].compareTo("")!=0){
                                PanelArr[iFinal][jFinal].setBackground(Color.black);
                                LabelArr[iFinal][jFinal].setText("-3");
                           }
                           else{
                                PanelArr[iFinal][jFinal].setBackground(Color.yellow);
                                startEndArr[1] = iFinal+" "+jFinal;
                                LabelArr[iFinal][jFinal].setText("3");
                           }
                           barrierHash.put(iFinal+","+jFinal,3);
                       }
                       
                       if(clickedArr[iFinal][jFinal]%4==0){
                           PanelArr[iFinal][jFinal].setBackground(Color.white);
                           barrierHash.remove(iFinal+","+jFinal);
                           LabelArr[iFinal][jFinal].setText("");
                       }

                    }

                    @Override
                    public void mouseEntered(MouseEvent e) {
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                    }
                });
                
               
                
                try{
                   if(Integer.parseInt(LabelArr[i][j].getText())==-1){
                    
                    }
                }
                catch(Exception e){
                    PanelArr[i][j].add(LabelArr[i][j], BorderLayout.CENTER);
                }
                
                
                f.add(PanelArr[i][j]);
                f.repaint();
                
            }
        }

        JButton startSimulation = new JButton();
        startSimulation.setText("Start");
        startSimulation.setBounds(30*(width)+30, 30*height/2, 100,30);
       
        JButton reset = new JButton();
        reset.setText("Reset");
        reset.setBounds(30*(width)+30,30*height/2+35,100,30);
        
        JButton random = new JButton();
        random.setText("Random");
        random.setBounds(30*(width)+30,30*height/2+70,100,30);
        
        
        reset.addActionListener(new ActionListener(){
            @Override
            
            //Reset the board without resetting the walls
            public void actionPerformed(ActionEvent e) {
                startSimulation.setEnabled(true);
                random.setEnabled(true);
                
                for(int i = 0;i<height;i++){
                    for(int j = 0;j<width;j++){
                        
                        if(!LabelArr[i][j].getText().equals("-2")){
                            LabelArr[i][j].setText("");
                            PanelArr[i][j].setBackground(Color.white);
                            
                            startEndArr[0] = "";
                            startEndArr[1] = "";
                        }
                        if(LabelArr[i][j].getText().equals("2") || LabelArr[i][j].getText().equals("3")){
                            clickedArr[i][j] = 0;
                        }
                        
                        LabelArr[i][j].setVisible(false);
                    }
                }
            }
        });
        
        
        
        random.addActionListener(new ActionListener(){
            @Override
            //Reset whole table and Random generate walls.
            public void actionPerformed(ActionEvent e) {
                
                for(int i = 0;i<height;i++){
                    for(int j = 0;j<width;j++){
                        PanelArr[i][j].setBackground(Color.white);
                        LabelArr[i][j].setText("");

                        try{
                            barrierHash.remove(i+","+j, 1);
                        }
                        catch(Exception ev){
                            
                        }
                        
                        double rand = Math.random();
                        if(rand <0.3){
                            PanelArr[i][j].setBackground(Color.gray);
                            LabelArr[i][j].setText("-2");
                            PanelArr[i][j].repaint();
                            LabelArr[i][j].repaint();
                            
                            barrierHash.put(i+","+j, 1);
                        }
                    }
                }
            }
        });
        
        
        ArrayList<String> q = new ArrayList<String>();
        
        startSimulation.addActionListener(new ActionListener() {
                
            @Override
            public void actionPerformed(ActionEvent e){
                
                //Validate whether there is invalid pixel
                for(int i = 0;i<height;i++){
                    for(int j = 0;j<width;j++){
                        if(LabelArr[i][j].getText().equals("-3")){
                            JOptionPane.showMessageDialog(f, "There is invalid pixel","Error",JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                
                random.setEnabled(false);
                startSimulation.setEnabled(false);
                
                //Disclose all labels within text
                for(int i = 0;i<height;i++){
                    for(int j = 0;j<width;j++){
                        LabelArr[i][j].setVisible(true);
                    }
                }
                q.clear();
                
                //Record the starting and ending pixels location
                final String startPoint = startEndArr[0];
                final String endPoint = startEndArr[1];
                
                int startPointX = splitToInt(startPoint,0);
                int startPointY = splitToInt(startPoint,1);
                int endPointX = splitToInt(endPoint,0);
                int endPointY = splitToInt(endPoint,1);
                
                //Append 0 to starting pixel's label
                LabelArr[startPointX][startPointY].setText("0");
                LabelArr[endPointX][endPointY].setText("");
                q.add(startPoint);
                

                //Add a timer to run the simulation using BFS
                javax.swing.Timer t = new javax.swing.Timer(10, new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String curPos = null;
                        
                        try{
                
                            curPos = q.get(0);
                        }
                        catch(Exception ex){
                            return;
                        }
                        
                        q.remove(0);
                        int newNodeX = splitToInt(curPos, 0);
                        int newNodeY = splitToInt(curPos, 1);  
                        
                        //If destination pixel is reached, trace back the path.
                        if(LabelArr[endPointX][endPointY].getText().compareTo("")!=0){
                            int[] cur = {Integer.parseInt(LabelArr[endPointX][endPointY].getText()),endPointX,endPointY};
                            
                            javax.swing.Timer t2 = new javax.swing.Timer(100, new ActionListener(){
                                @Override
                                public void actionPerformed(ActionEvent eve) {
                                        int left,right,top,bottom;
                                        int flag = 0;
                                        try{
                                            //Find whether left pixel has a label equals to [current pixel label] - 1
                                            left = Integer.parseInt(LabelArr[cur[1]-1][cur[2]].getText());
                                            if(left==cur[0]-1 && flag==0){
                                                PanelArr[cur[1]-1][cur[2]].setBackground(Color.cyan);
                                                cur[1] -= 1;   
                                                cur[0] -= 1;
                                                flag = 1;
                                            }
                                        }
                                        catch(Exception ex){

                                        }

                                        try{
                                            right = Integer.parseInt(LabelArr[cur[1]+1][cur[2]].getText());
                                            if(right==cur[0]-1 && flag == 0){
                                                PanelArr[cur[1]+1][cur[2]].setBackground(Color.cyan);
                                                cur[1] += 1;  
                                                cur[0] -= 1;
                                                flag = 1;
                                            }
                                        }
                                        catch(Exception ex){

                                        }

                                        try{
                                            top = Integer.parseInt(LabelArr[cur[1]][cur[2]+1].getText());
                                            if(top==cur[0]-1 && flag == 0){
                                                PanelArr[cur[1]][cur[2]+1].setBackground(Color.cyan);
                                                cur[2] += 1;
                                                cur[0] -= 1;
                                                flag = 1;
                                            }
                                        }
                                        catch(Exception ex){
                                        }
                                        try{
                                            bottom = Integer.parseInt(LabelArr[cur[1]][cur[2]-1].getText());
                                            if(bottom==cur[0]-1 && flag == 0){
                                                PanelArr[cur[1]][cur[2]-1].setBackground(Color.cyan);
                                                cur[2] -= 1;      
                                                cur[0] -= 1;
                                                flag = 1;
                                            }
                                        }
                                        catch(Exception ex){
                                        }
                                        if(cur[0] == 1){
                                            ((javax.swing.Timer)eve.getSource()).stop();
                                        }
                                    }                                  
                                });
                            
                            //Run call back
                            t2.start();
                            

                            //Stop tracing
                            ((javax.swing.Timer)e.getSource()).stop();
                        }
                        
                        else{
                            
                        }
                        
                        //Paint visited pixels
                        if(newNodeX-1>=0){
                            if(LabelArr[newNodeX-1][newNodeY].getText().compareTo("")==0  ){
                                LabelArr[newNodeX-1][newNodeY].setText(Integer.parseInt(LabelArr[newNodeX][newNodeY].getText())+1+"");
                                PanelArr[newNodeX-1][newNodeY].setBackground(Color.green);
                                PanelArr[newNodeX-1][newNodeY].repaint();
                                f.repaint();


                                q.add(newNodeX-1+" "+newNodeY);
                            }
                            if(newNodeX-1==endPointX && newNodeY==endPointY){
                                PanelArr[newNodeX-1][newNodeY].setBackground(Color.YELLOW);
                            }

                        }
                        if(newNodeX+1<height){
                            if(LabelArr[newNodeX+1][newNodeY].getText().compareTo("")==0 ){
                                LabelArr[newNodeX+1][newNodeY].setText(Integer.parseInt(LabelArr[newNodeX][newNodeY].getText())+1+"");
                                PanelArr[newNodeX+1][newNodeY].setBackground(Color.green);
                                PanelArr[newNodeX+1][newNodeY].repaint();
                                f.repaint();

                                q.add(newNodeX+1+" "+newNodeY);
                            }
                            if(newNodeX+1==endPointX && newNodeY==endPointY){
                                PanelArr[newNodeX+1][newNodeY].setBackground(Color.YELLOW);
                            }
                        }
                         if(newNodeY-1>=0){
                            if(LabelArr[newNodeX][newNodeY-1].getText().compareTo("")==0 ){
                                LabelArr[newNodeX][newNodeY-1].setText(Integer.parseInt(LabelArr[newNodeX][newNodeY].getText())+1+"");
                                PanelArr[newNodeX][newNodeY-1].setBackground(Color.green);
                                PanelArr[newNodeX][newNodeY-1].repaint();
                                f.repaint();

                                q.add(newNodeX+" "+(newNodeY-1));

                            }
                            if(newNodeX==endPointX && newNodeY-1==endPointY){
                                 PanelArr[newNodeX][newNodeY-1].setBackground(Color.YELLOW);
                            }

                        }
                        if(newNodeY+1<width){
                            if(LabelArr[newNodeX][newNodeY+1].getText().compareTo("")==0){
                                LabelArr[newNodeX][newNodeY+1].setText(Integer.parseInt(LabelArr[newNodeX][newNodeY].getText())+1+"");
                                PanelArr[newNodeX][newNodeY+1].setBackground(Color.green);
                                PanelArr[newNodeX][newNodeY+1].repaint();
                                f.repaint();

                                q.add(newNodeX+" "+(newNodeY+1));
                            }
                            if(newNodeX==endPointX && newNodeY+1==endPointY){
                                 PanelArr[newNodeX][newNodeY+1].setBackground(Color.YELLOW);

                            }
                        }
                    }
                });
                
                //Run tracking
                t.start();
                
                
                
                
                
                    
            }
            
            
            
        });
        
        //Append the 3 buttons at frame
        f.add(startSimulation);
        f.add(reset);
        f.add(random);
        f.repaint();
    }
    
    public static int splitToInt(String s, int index){
        return Integer.parseInt(s.split(" ")[index]);
    }
    
}
