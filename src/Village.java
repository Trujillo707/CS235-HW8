import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.Math.*;
import java.util.HashMap;
import java.util.concurrent.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Village {
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            AppFrame frame = new AppFrame();
            frame.setTitle("Village");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
        });
        
    }
}



class imageComponent extends JComponent
{
   private static final int DEFAULT_WIDTH = 600;
   private static final int DEFAULT_HEIGHT = 400;
   private villageData village;
   private Image image;
   
    imageComponent(villageData village) {
        setOpaque(true);                    
        setBackground(new Color(10, 200, 100));
        image = new ImageIcon("images/grass.png").getImage();
        this.village = village;
    }

   public void paintComponent(Graphics g){
        
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;    
        
        g2.setColor(getBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setFont(new Font("Serif", Font.BOLD, 24));
        g2.setColor(new Color(50, 50, 25));
        g2.drawString("Program", 250, 200);
        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 4; j++){
                if (village.getBuilding(i, j).equals("empty")){
                    changeImage("images/grass.png");
                }
                else if (village.getBuilding(i, j).equals("houses")){
                    changeImage("images/houses.png");
                }
                else if (village.getBuilding(i, j).equals("farm")){
                    changeImage("images/farm.png");
                }
                else if (village.getBuilding(i, j).equals("figs")){
                    changeImage("images/figs.png");
                }
                else if (village.getBuilding(i, j).equals("olives")){
                    changeImage("images/olives.png");
                }
                else if (village.getBuilding(i, j).equals("potatoes")){
                    changeImage("images/potatoes.png");
                }
                else{
                    changeImage("images/grass.png");
                }


                g2.drawImage(image, i * 100, j * 100, this);      
            }
        }

        
        g2.dispose();
    
    }
    
   public void changeImage(String new_image){

    image = new ImageIcon(new_image).getImage();
   } 
    
    

   public Dimension getPreferredSize(){
        return new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT); 
    }
}




// Separate class for the window
class AppFrame extends JFrame {

    private final JButton houseButton = new JButton("Add Houses");
    private final JButton farmButton = new JButton("Add Farm");
    private final JButton figsButton = new JButton("Add Figs");
    private final JButton olivesButton = new JButton("Add Olives");
    private final JButton potatoButton = new JButton("Add Potatoes");
    //private final JButton sellButton = new JButton("Sell");


    private final JLabel label1 = new JLabel("Money: 0");
    private final JLabel label2 = new JLabel("Wheat1: 0");
    private final JLabel label3 = new JLabel("Figs: 0");
    private final JLabel label4 = new JLabel("Olives: 0");
    private final JLabel label5 = new JLabel("Potatoes: 0");


    private villageData village = new villageData();
    private imageComponent image_block = new imageComponent(village);
    private int houseCount = 0;
    private int farmCount = 0;
    private int figOrchardCount = 0;
    private int oliveGrovesCount = 0;
    private int potatoFieldCount = 0; 
        
    private WorkerThread worker;

    AppFrame() {
        
        setPreferredSize(new Dimension(633, 600));
        setLayout(new BorderLayout(10, 10));

        // Top panel: labels
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.add(label1);
        top.add(label2);
        top.add(label3);
        top.add(label4);
        top.add(label5);      

        // Center panel: buttons
        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        center.add(houseButton);
        center.add(farmButton);
        center.add(figsButton);
        center.add(olivesButton);
        center.add(potatoButton);
        //center.add(btnSix);

        // Bottom panel: add an image
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        bottom.add(image_block);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        wireEvents();

        worker = new WorkerThread(this, village);
        worker.start();
        
    }

    private void wireEvents() {
        // Button 1 click
        houseButton.addActionListener((ActionEvent event) -> {
            
            houseCount++;
            //label1.setText("Houses: " + count1); 
            village.addBuilding("houses");     
            image_block.repaint();  
            
        });

        // Button 2 click
        farmButton.addActionListener((ActionEvent event) -> {
            
            farmCount++;
            //label2.setText("Farms: " + count2);    
            
            village.addBuilding("farm");    
            image_block.repaint();  
            
        });

        // Button 3 click
        figsButton.addActionListener((ActionEvent event) -> {
            
            figOrchardCount++;
            //label3.setText("Fig Orchards: " + count3);    
             
            village.addBuilding("figs");    
            image_block.repaint();  
            
        });

        // Button 4 click
        olivesButton.addActionListener((ActionEvent event) -> {
            
            oliveGrovesCount++;
            //label4.setText("Olive Groves: " + count4);    
             
            village.addBuilding("olives");    
            image_block.repaint();  
            
        });
        
        // Button 5 click
        potatoButton.addActionListener((ActionEvent event) -> {
            
            potatoFieldCount++;
            //label5.setText("Potato Fields: " + count5);    
             
            village.addBuilding("potatoes");    
            image_block.repaint();  
            
        });
       
    }

    public void updateSupplies(String name, int amount){

        if (name.equals("money")){
            village.incrementSupply("money", amount);
            label1.setText("Money: " + village.getSupply("money"));
        }
        else if (name.equals("wheat")){
            village.incrementSupply("wheat", amount);
            label2.setText("wheat2: " + village.getSupply("wheat"));
        }
        else if (name.equals("figs")){
            village.incrementSupply("figs", amount);
            label3.setText("figs: " + village.getSupply("figs"));
            //label2.setText("wheat2: " + village.getSupply("wheat"));
        }
        else if (name.equals("olives")){
            village.incrementSupply("olives", amount);
            label4.setText("olives: " + village.getSupply("olives"));
        }
        else if (name.equals("potatoes")){
            village.incrementSupply("potatoes", amount);
            label5.setText("potatoes: " + village.getSupply("potatoes"));
        }
    }
}

class villageData{

    private String[][] buildings = new String[6][4];
    private HashMap<String, Integer> supplies = new HashMap<String, Integer>();

    public villageData(){
        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 4; j++){
                buildings[i][j] = "empty";        
            }
        }
        
        supplies.putIfAbsent("money", 100);
        supplies.putIfAbsent("wheat", 100);
        supplies.putIfAbsent("potatoes", 0);
        supplies.putIfAbsent("figs", 0);
        supplies.putIfAbsent("olives", 0);

    }

    public String getBuilding(int i, int j){
        return buildings[i][j];
    }

    public void setBuilding(int i, int j, String name){
        buildings[i][j] = name;
    }

    public void addBuilding(String name){
        
        Boolean found = false;

        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 4; j++){
                if(buildings[i][j].equals("empty")){
                    buildings[i][j] = name;
                    found = true;
                    break;
                }        
            }
            if(found){
                break;
            }
        }
    }

    public void putSupply(String key, int value){
        supplies.put(key, value);
    }

    public void incrementSupply(String key, int value){
        supplies.put(key, (int)(supplies.get(key)) + value);
    }

    public void incrementSupply(String key){
        supplies.put(key, (int)(supplies.get(key)) + 1);
    }

    public int getSupply(String key){
        return (int)(supplies.get(key));
    }




}


class WorkerThread extends Thread{
    private villageData village;
    private AppFrame frame;

    public WorkerThread(){}
        
    public WorkerThread(AppFrame frame, villageData village){
        this.frame = frame;
        this.village = village;
    }
    
   
    //the special run method
    public void run(){

        long counter = 0;
        while (true) {
           
            // Update Swing safely:
            SwingUtilities.invokeLater(() -> {
                
                for(int i = 0; i < 6; i++){
                    for(int j = 0; j < 4; j++){
                        if(village.getBuilding(i, j).equals("houses")){
                            //update the window
                            frame.updateSupplies("potatoes", -10);
                        }
                        else if(village.getBuilding(i, j).equals("farm")){
                            frame.updateSupplies("wheat", 10);
                        }
                        else if(village.getBuilding(i, j).equals("figs")){
                            frame.updateSupplies("figs", 10);
                        }
                        else if(village.getBuilding(i, j).equals("olives")){
                            frame.updateSupplies("olives", 10);
                        }
                        else if(village.getBuilding(i, j).equals("potatoes")){
                            frame.updateSupplies("potatoes", 20);
                        }
                    }
                }            
            
            });

            try { Thread.sleep(900); } catch (InterruptedException ignored) { }
        }
    }

}


//javac -d bin src\Village.java 
//java -cp bin Village

