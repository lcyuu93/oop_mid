
package hw_03;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FunctionCalculator extends JFrame {
	private JTextField inputField;
	public FunctionCalculator() {
        setTitle("calculator");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //設定視窗的排版
        setLayout(new GridLayout(3,1,10,10));

        //input
        JPanel inputPanel = new JPanel (new FlowLayout(FlowLayout.CENTER));
        inputPanel.add(new JLabel("請輸入數字"));
        inputField=new JTextField(15);
        inputPanel.add(inputField);
        add(inputPanel);

        //按鈕
        JPanel buttonPanel =new JPanel (new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(new JLabel("請點選函數:"));
        JButton expButton = new JButton("exp");
        JButton logButton = new JButton("log");
        JButton sinButton = new JButton("sin");
        JButton cosButton = new JButton("cos");
        buttonPanel.add(expButton);
        buttonPanel.add(logButton);
        buttonPanel.add(sinButton);
        buttonPanel.add(cosButton);
        add(buttonPanel);

        


        //listener

        ActionListener listener = new ActionListener() {
            

            @Override
            public void actionPerformed(ActionEvent e){
                 String inputMessage = inputField.getText().trim();
                 if(inputMessage.isEmpty()){
                    JOptionPane.showMessageDialog(FunctionCalculator.this, "請輸入數字！", "輸入錯誤", JOptionPane.ERROR_MESSAGE);
                    return;
                 }
                 if (inputMessage.startsWith("0") && inputMessage.length() > 1 && inputMessage.charAt(1) != '.') {
                     JOptionPane.showMessageDialog(FunctionCalculator.this,"輸入格式錯誤：整數不應以 0 開頭。","輸入格式錯誤",JOptionPane.ERROR_MESSAGE);
                     return;
                 }
                 
                 try{
                    double num= Double.parseDouble(inputMessage);
                    String functionName=" ";
                    double result=0;
                    //command will return exp log cos sin
                    String command =e.getActionCommand();
                    
                    switch (command) {
                        case "exp":
                            result=Math.exp(num);
                            functionName="exp";
                            break;
                        
                        case "log":
                            result=Math.log10(num);
                            functionName="log";
                            break;
                        case "sin":
                            result=Math.sin(Math.toRadians(num));
                            functionName="sin";
                            break;
                        case "cos":
                            result=Math.cos(Math.toRadians(num));
                            functionName="cos";
                            break;
                                            }
                String message=String.format("%s(%s)的計算結果是%f",functionName,inputMessage,result);
                JOptionPane.showMessageDialog(FunctionCalculator.this, message, "計算結果", JOptionPane.INFORMATION_MESSAGE);
                 }
                 catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(FunctionCalculator.this, "請輸入有效的數字！", "輸入錯誤", JOptionPane.ERROR_MESSAGE);
                 }


            }
        };
        expButton.addActionListener(listener);
        logButton.addActionListener(listener);
        sinButton.addActionListener(listener);
        cosButton.addActionListener(listener);
	}

    public static void main(String[] args) {
    
        
        SwingUtilities.invokeLater(() -> {
            new FunctionCalculator().setVisible(true);
        });
    }
} 

