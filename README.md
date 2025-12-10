package Selfcheckout_Pos;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class POS
    {
     public POS()   // BlueJ can call this!
    {
        new MainWindow();
    }
    public static void main(String[] args)
    {
        new MainWindow();
    }
}
 class ImpInfo{
    String n;
    String pno;
    static ArrayList<String> itemid = new ArrayList<>();
    static ArrayList<String> itemname = new ArrayList<>();
    static ArrayList<Integer> quantity = new ArrayList<>();
    static ArrayList<Double> uc = new ArrayList<>();
}




// ---------------- Main Window ----------------
class MainWindow extends JFrame
{
    ImpInfo info = new ImpInfo();
    public MainWindow()
    {
        setTitle("Main POS Window");
        setSize(10000, 10000);
        setLayout(new FlowLayout());
        new ImpInfo();
        //JButton btn = new JButton("Open Checkout Window");
        //btn.setBounds(100, 100, 200, 40);

        //btn.addActionListener(e -> {
            //new CheckoutWindow();
        //});

        //add(btn);
        
        
        
        setLayout(new FlowLayout());  
        ImageIcon icon = new ImageIcon("download.jpeg");
        JLabel imgLabel = new JLabel(icon);
        add(imgLabel);
        add(new JLabel("Welcome to Walmart SelfCheckout"));
        add(Box.createHorizontalStrut(10000));
        add(new JLabel("1st Avenue , Manhattan , USA"));
        add(Box.createHorizontalStrut(10000));
        add(Box.createHorizontalStrut(10000));
        add(new JLabel("Please enter your Phone number:"));
        JTextField phonenumber=new JTextField(15);
        add(phonenumber);
        JButton btn=new JButton("verify");
        add(btn);
        

        
        btn.addActionListener(e -> {
        String pno = phonenumber.getText();
        
        info.pno = pno;
        // Basic validation
        if (pno.length() != 10 || !pno.matches("\\d+")) {
        JOptionPane.showMessageDialog(this, "Invalid phone number format!");
        return;
        }

        try {
            Connection con = DBConnection.getConnection();
        
            String query = "SELECT cust_name FROM user_details WHERE phone_number = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, pno);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
            String name = rs.getString("cust_name");
            info.n = name;
            JOptionPane.showMessageDialog(this, "Welcome, " + name + "!");
            } else {
            JOptionPane.showMessageDialog(this, "Phone number not found!");
            }
            
            con.close();
            new AddItems(info);
        }catch (Exception ex) {
                ex.printStackTrace();
        }
        });

        
         // 20 = width in characters
        
        setVisible(true);
    }
}

// ---------------- Checkout Window ----------------
class CheckoutWindow extends JFrame
{
    ImpInfo info;
    public CheckoutWindow()
    {
        
        setTitle("Checkout Window");
        setSize(300, 200);
        setLayout(new FlowLayout());

        JLabel l = new JLabel("Checkout Window Opened!");
        l.setBounds(50, 50, 200, 30);
        add(l);

        setVisible(true);
    }
}
//------------------ ADD ITEMS PAGE-------------------

class AddItems extends JFrame{
    ImpInfo info;
    public AddItems(ImpInfo info){
        this.info = info;
        setTitle("Items Addition Page");
        setSize(10000,10000)
        ;
      
       setLayout(new GridLayout(6, 1, 10, 10));
       add(new JLabel("Now you can add your items based on the required catogory"));
       add(Box.createHorizontalStrut(10000));
       JButton opt1=new JButton("Grocery");
       add(opt1);
       JButton opt2=new JButton("Household Essentials");
       add(opt2);
       JButton opt3=new JButton("Health & Personal Care");
       add(opt3);
       JButton opt4=new JButton("Electronics");
       add(opt4);
       JButton opt5=new JButton("Home & Kitchen");
       add(opt5);
       JButton opt6=new JButton("Billing");
       add(opt6);
            opt1.addActionListener(e -> new GroceryPage());
        opt2.addActionListener(e -> new HouseholdPage());
        opt3.addActionListener(e -> new HealthPage());
        opt4.addActionListener(e -> new ElectronicsPage());
       opt5.addActionListener(e -> new HomeKitchenPage());
       opt6.addActionListener(e-> new Billing(info));
       setVisible(true);
    }
}
class GroceryPage extends JFrame {
    public GroceryPage() {

        setTitle("Grocery");
        setSize(600, 500);
        setLayout(new BorderLayout());   // IMPORTANT

        String[] columns = {"Barcode", "Item Name", "Section", "Stock", "Cost"};
        ArrayList<String[]> rows = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Inventory WHERE Section = 1";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("barcode_number"),
                    rs.getString("item_name"),
                    rs.getString("Section"),
                    rs.getString("no_of_items"),
                    rs.getString("cost")
                });
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[][] data = new String[rows.size()][5];
        for (int i = 0; i < rows.size(); i++)
            data[i] = rows.get(i);

        JTable table = new JTable(data, columns);

        // TABLE — CENTER
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTON — SOUTH
        JButton btn1 = new JButton("Add an Item");
        add(btn1, BorderLayout.SOUTH);

        btn1.addActionListener(e -> new AddAnItem());

        setVisible(true);
    }
}

class HouseholdPage extends JFrame{
    public  HouseholdPage(){
       setTitle("House Hold Items");
       setSize(600, 500);
        setLayout(new BorderLayout());   // IMPORTANT

        String[] columns = {"Barcode", "Item Name", "Section", "Stock", "Cost"};
        ArrayList<String[]> rows = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Inventory WHERE Section = 2";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("barcode_number"),
                    rs.getString("item_name"),
                    rs.getString("Section"),
                    rs.getString("no_of_items"),
                    rs.getString("cost")
                });
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[][] data = new String[rows.size()][5];
        for (int i = 0; i < rows.size(); i++)
            data[i] = rows.get(i);

        JTable table = new JTable(data, columns);

        // TABLE — CENTER
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTON — SOUTH
        JButton btn1 = new JButton("Add an Item");
        add(btn1, BorderLayout.SOUTH);

        btn1.addActionListener(e -> new AddAnItem());

        setVisible(true);
    }
}
class HealthPage  extends JFrame{
    public  HealthPage(){
       setTitle("Health Page");
       setSize(600, 500);
        setLayout(new BorderLayout());   // IMPORTANT

        String[] columns = {"Barcode", "Item Name", "Section", "Stock", "Cost"};
        ArrayList<String[]> rows = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Inventory WHERE Section = 3";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("barcode_number"),
                    rs.getString("item_name"),
                    rs.getString("Section"),
                    rs.getString("no_of_items"),
                    rs.getString("cost")
                });
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[][] data = new String[rows.size()][5];
        for (int i = 0; i < rows.size(); i++)
            data[i] = rows.get(i);

        JTable table = new JTable(data, columns);

        // TABLE — CENTER
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTON — SOUTH
        JButton btn1 = new JButton("Add an Item");
        add(btn1, BorderLayout.SOUTH);

        btn1.addActionListener(e -> new AddAnItem());

        setVisible(true);
    }
}
class ElectronicsPage extends JFrame{
    public  ElectronicsPage(){
       setTitle("Health Page");
       setSize(600, 500);
        setLayout(new BorderLayout());   // IMPORTANT

        String[] columns = {"Barcode", "Item Name", "Section", "Stock", "Cost"};
        ArrayList<String[]> rows = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Inventory WHERE Section = 4";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("barcode_number"),
                    rs.getString("item_name"),
                    rs.getString("Section"),
                    rs.getString("no_of_items"),
                    rs.getString("cost")
                });
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[][] data = new String[rows.size()][5];
        for (int i = 0; i < rows.size(); i++)
            data[i] = rows.get(i);

        JTable table = new JTable(data, columns);

        // TABLE — CENTER
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTON — SOUTH
        JButton btn1 = new JButton("Add an Item");
        add(btn1, BorderLayout.SOUTH);

        btn1.addActionListener(e -> new AddAnItem());

        setVisible(true);
    }
}
class HomeKitchenPage extends JFrame{
    public HomeKitchenPage(){
        setTitle("Home Kitchen");
        setSize(600, 500);
        setLayout(new BorderLayout());   // IMPORTANT

        String[] columns = {"Barcode", "Item Name", "Section", "Stock", "Cost"};
        ArrayList<String[]> rows = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Inventory WHERE Section = 5";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("barcode_number"),
                    rs.getString("item_name"),
                    rs.getString("Section"),
                    rs.getString("no_of_items"),
                    rs.getString("cost")
                });
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[][] data = new String[rows.size()][5];
        for (int i = 0; i < rows.size(); i++)
            data[i] = rows.get(i);

        JTable table = new JTable(data, columns);

        // TABLE — CENTER
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTON — SOUTH
        JButton btn1 = new JButton("Add an Item");
        add(btn1, BorderLayout.SOUTH);

        btn1.addActionListener(e -> new AddAnItem());

        setVisible(true);
    }
}
class AddAnItem extends JFrame{
    public AddAnItem(){
        //window specifications 1
        setTitle("Item Addition");
        setSize(1000,1000);
        setLayout(new FlowLayout());
        //message
        add(new JLabel("Add Item"));
        //breakline
        add(Box.createHorizontalStrut(10000));
        //barcode number
        add(new JLabel("Barcode Number"));
        JTextField bid=new JTextField(15);
        add(bid);
        add(Box.createHorizontalStrut(10000));
        //quantity number
        add(new JLabel("quantity"));
        JTextField q= new JTextField(5);
        add(q);
        
        //Add item
        JButton btn=new JButton("Add Item");
        add(btn);
        //adding action to the button
        btn.addActionListener(e->{
            String bc=bid.getText();
            String qua=q.getText();
            int qty = Integer.parseInt(qua);
            try{
                Connection con=DBConnection.getConnection();
                String sql = "SELECT item_name, cost FROM Inventory WHERE barcode_number = ?";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1, bc);
                ResultSet rs = stmt.executeQuery();
                
                if(rs.next()){
                String name=rs.getString("item_name");
                double cost=rs.getDouble("cost");
                ImpInfo.itemid.add(bc);
                ImpInfo.itemname.add(name);
                ImpInfo.quantity.add(qty);
                ImpInfo.uc.add(cost);
                
                
                
                con.close();
            }}
            catch(Exception ex){
                ex.printStackTrace();
            }
        });
        
        
        
        setVisible(true);
    }
}
class Billing extends JFrame {

    ImpInfo info;

    public Billing(ImpInfo info) {

        setTitle("Billing");
        setSize(500, 700);
        setLayout(new BorderLayout());

        JTextArea bill = new JTextArea();
        bill.setFont(new Font("Monospaced", Font.PLAIN, 14));
        bill.setEditable(false);

        // ===== DATE & TIME =====
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter dateFmt =
                java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy");
        java.time.format.DateTimeFormatter timeFmt =
                java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss");

        String todayDate = now.format(dateFmt);
        String todayTime = now.format(timeFmt);

        StringBuilder sb = new StringBuilder();

        sb.append("====================================\n");
        sb.append("          WALMART SELFCHECKOUT\n");
        sb.append("         1st Avenue, Manhattan\n");
        sb.append("====================================\n");
        sb.append("Date: " + todayDate + "     Time: " + todayTime + "\n");
        sb.append("====================================\n\n");

        sb.append("Customer Name : " + info.n + "\n");
        sb.append("Phone Number  : " + info.pno + "\n");
        sb.append("------------------------------------\n");
        sb.append(String.format("%-15s %-5s %-7s %-7s\n", "Item", "Qty", "Rate", "Total"));
        sb.append("------------------------------------\n");

        double grandTotal = 0;

        for (int i = 0; i < info.itemid.size(); i++) {

            String item = info.itemname.get(i);
            int qty = info.quantity.get(i);
            double rate = info.uc.get(i);
            double total = qty * rate;

            grandTotal += total;

            sb.append(String.format("%-15s %-5d %-7.2f %-7.2f\n",
                    item, qty, rate, total));
        }

        sb.append("------------------------------------\n");
        sb.append(String.format("Grand Total:           %.2f\n", grandTotal));
        sb.append("Items Purchased:       " + info.itemid.size() + "\n");
        sb.append("------------------------------------\n\n");

        // ===== WALMART RECEIPT ENDING =====
        sb.append("  Thank you for shopping at Walmart!\n");
        sb.append("  Low Prices You Can Trust. Every Day.\n\n");
        sb.append("  For product support or warranty info:\n");
        sb.append("  www.walmart.com/support\n");
        sb.append("  1-877-968-6391\n");
        sb.append("====================================\n");
        sb.append("           *** CUSTOMER COPY ***\n");
        sb.append("====================================");
        sb.append(
        
        "    You have purchased an\n" +
        "Extended Protection Plan administered\n" +
        "by N.E.W. Please keep your receipt;\n" +
        "it is required to file a claim and/or\n" +
        "register your plan. Full program\n" +
        "terms and conditions are available\n" +
        "at checkout registers in this store\n" +
        "and online at\n" +
        "www.productassist.com/walmart; Call\n" +
        "1-877-968-6391 to file a claim\n" +
        "and/or ask questions regarding\n" +
        "plan coverage.\n" +
        "****************************************\n"
        );


        bill.setText(sb.toString());

        add(new JScrollPane(bill), BorderLayout.CENTER);

        setVisible(true);
    }
}

