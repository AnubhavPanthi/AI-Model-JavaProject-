import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.io.*;
public class SubscriptionGUI extends JFrame implements ActionListener {
    // ArrayList to store AIModel plans
    private ArrayList<AIModel> plans = new ArrayList<>();
    // Text fields
    private JTextField txtModelName, txtPrice, txtParameters, txtContextWindow,txtPrompts, txtTeamSlots, txtPromptText, txtTeamMember, txtIndex;
    // Buttons
    private JButton btnAddPersonal, btnAddPro, btnDisplayAll, btnClear,btnGivePrompt, btnAddTeam, btnCheckType,btnExport, btnLoad, btnClearFile;
    // Output area
    private JTextArea outputArea;
    public SubscriptionGUI() {
        super("Subscription Manager");
        //Layout
        setLayout(new BorderLayout());
        //Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(10, 2));
        inputPanel.add(new JLabel("Model Name:"));
        txtModelName = new JTextField();
        inputPanel.add(txtModelName);
        inputPanel.add(new JLabel("Price (per 1 lakh tokens):"));
        txtPrice = new JTextField();
        inputPanel.add(txtPrice);
        inputPanel.add(new JLabel("Parameter Count (billions):"));
        txtParameters = new JTextField();
        inputPanel.add(txtParameters);
        inputPanel.add(new JLabel("Context Window:"));
        txtContextWindow = new JTextField();
        inputPanel.add(txtContextWindow);
        inputPanel.add(new JLabel("Initial Prompts (PersonalPlan):"));
        txtPrompts = new JTextField();
        inputPanel.add(txtPrompts);
        inputPanel.add(new JLabel("Team Slots (ProPlan):"));
        txtTeamSlots = new JTextField();
        inputPanel.add(txtTeamSlots);
        inputPanel.add(new JLabel("Prompt Text:"));
        txtPromptText = new JTextField();
        inputPanel.add(txtPromptText);
        inputPanel.add(new JLabel("Team Member Name:"));
        txtTeamMember = new JTextField();
        inputPanel.add(txtTeamMember);
        inputPanel.add(new JLabel("Index Number:"));
        txtIndex = new JTextField();
        inputPanel.add(txtIndex);
        add(inputPanel, BorderLayout.NORTH);
        //Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4));
        btnAddPersonal = new JButton("Add Personal Plan");
        btnAddPro = new JButton("Add Pro Plan");
        btnDisplayAll = new JButton("Display All");
        btnClear = new JButton("Clear");
        btnGivePrompt = new JButton("Give Prompt");
        btnAddTeam = new JButton("Add Team Member");
        btnCheckType = new JButton("Check Plan Type");
        btnExport = new JButton("Export to File");
        btnLoad = new JButton("Load From File");
        btnClearFile = new JButton("Clear File");
        buttonPanel.add(btnAddPersonal);
        buttonPanel.add(btnAddPro);
        buttonPanel.add(btnDisplayAll);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnGivePrompt);
        buttonPanel.add(btnAddTeam);
        buttonPanel.add(btnCheckType);
        buttonPanel.add(btnExport);
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnClearFile);  
        add(buttonPanel, BorderLayout.CENTER);
        // === Output Area ===
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);
        // === Event Handling ===
        btnAddPersonal.addActionListener(this);
        btnAddPro.addActionListener(this);
        btnDisplayAll.addActionListener(this);
        btnClear.addActionListener(this);
        btnGivePrompt.addActionListener(this);
        btnAddTeam.addActionListener(this);
        btnCheckType.addActionListener(this);
        btnExport.addActionListener(this);
        btnLoad.addActionListener(this);
        btnClearFile.addActionListener(this);
        // === Frame Settings ===
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    // === Helper: Validate Index ===
    private int getValidIndex() {
        int index = -1;
        try {
            index = Integer.parseInt(txtIndex.getText());
            if (index < 0 || index >= plans.size()) {
                JOptionPane.showMessageDialog(this, "Index out of range.");
                return -1;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid index number.");
            return -1;
        }
        return index;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnAddPersonal) {
                String name = txtModelName.getText();
                double price = Double.parseDouble(txtPrice.getText());
                long params = Long.parseLong(txtParameters.getText());
                int tokens = Integer.parseInt(txtPrompts.getText());
                PersonalPlan p = new PersonalPlan(name, price, params, tokens);
                plans.add(p);
                outputArea.setText("Personal Plan added:\n" + p.display());
            }
            else if (e.getSource() == btnAddPro) {
                String name = txtModelName.getText();
                double price = Double.parseDouble(txtPrice.getText());
                long params = Long.parseLong(txtParameters.getText());
                int slots = Integer.parseInt(txtTeamSlots.getText());
                ProPlan pro = new ProPlan(name, price, params, slots);
                plans.add(pro);
                outputArea.setText("Pro Plan added:\n" + pro.display());
            }
            else if (e.getSource() == btnDisplayAll) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < plans.size(); i++) {
                    sb.append("Index ").append(i).append(":\n")
                      .append(plans.get(i).display()).append("\n\n");
                }
                outputArea.setText(sb.toString());
            }
            else if (e.getSource() == btnClear) {
                txtModelName.setText("");
                txtPrice.setText("");
                txtParameters.setText("");
                txtContextWindow.setText("");
                txtPrompts.setText("");
                txtTeamSlots.setText("");
                txtPromptText.setText("");
                txtTeamMember.setText("");
                txtIndex.setText("");
                outputArea.setText("");
            }
            else if (e.getSource() == btnGivePrompt) {
                int index = getValidIndex();
                if (index != -1) 
            {   
                AIModel plan = plans.get(index);
                String prompt = txtPromptText.getText();
                if (plan instanceof PersonalPlan) 
                {
                    outputArea.setText(((PersonalPlan) plan).promptUsage(prompt));
                }
                else if (plan instanceof ProPlan) 
                {
                    outputArea.setText(((ProPlan) plan).promptUsage(prompt));
                } 
                else 
                {
                    JOptionPane.showMessageDialog(this, "Unknown plan type.");
                }
            }
            }
            else if (e.getSource() == btnAddTeam) {
                int index = getValidIndex();
                if (index != -1) 
                {
                    AIModel plan = plans.get(index);
                    if (plan instanceof ProPlan) {
                        String member = txtTeamMember.getText();
                        outputArea.setText(((ProPlan) plan).addMember(member));
                    } else 
                    {
                        JOptionPane.showMessageDialog(this, "Only ProPlan supports team collaboration.");
                    }
                }
            }
            else if (e.getSource() == btnCheckType) {
                int index = getValidIndex();
                if (index != -1) {
                    AIModel plan = plans.get(index);
                    if (plan instanceof PersonalPlan) {
                        outputArea.setText("This is a Personal Plan.");
                    } else if (plan instanceof ProPlan) {
                        outputArea.setText("This is a Pro Plan.");
                    } else {
                        outputArea.setText("Unknown plan type.");
                    }
                }
            }
            else if (e.getSource() == btnExport) {
                try (PrintWriter pw = new PrintWriter(new FileWriter("plans.txt"))) {
                    for (AIModel plan : plans) {
                        pw.println(plan.display());
                        pw.println("-----");
                    }
                }
                outputArea.setText("Plans exported to file.");
            }
            else if (e.getSource() == btnLoad) {
                try (BufferedReader br = new BufferedReader(new FileReader("plans.txt"))) {
                    String line;
                    StringBuilder sb = new StringBuilder();
                    while ((line = br.readLine()) != null) {
                        sb.append(line).append("\n");
                    }
                    outputArea.setText(sb.toString());
                }
            }
            else if (e.getSource() == btnClearFile) {
                try (PrintWriter pw = new PrintWriter(new FileWriter("plans.txt"))) {
                    // overwrite with nothing
                    outputArea.setText("plans.txt has been cleared.");
                }
            }
        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }
    //main method
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new SubscriptionGUI()
    );
    }
}
