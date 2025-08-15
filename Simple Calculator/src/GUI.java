import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class GUI {
    //Calculator logic class
    private Calculator calc;

    public GUI(){
        calc = new Calculator();

        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,800);

        JTextField display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 40));
        display.setPreferredSize(new Dimension(250,250));
        frame.add(display, BorderLayout.NORTH);

        JPanel buttonpanel = new JPanel();
        buttonpanel.setLayout(new GridLayout(4, 5, 2, 2));

        JButton clearbtn = new JButton("C");
        clearbtn.setFont(new Font("Arial", Font.PLAIN, 18));
        clearbtn.addActionListener(e -> display.setText(""));

        JButton backbtn = new JButton("<-");
        backbtn.setFont(new Font("Arial", Font.PLAIN, 18));
        backbtn.addActionListener(e -> {
            String text = display.getText();
            if(!text.isEmpty()){
                display.setText(text.substring(0, text.length()-1));
            }
        });
        JButton powerbtn = new JButton("^");
        powerbtn.setFont(new Font("Arial", Font.PLAIN, 18));
        powerbtn.addActionListener(e -> display.setText(display.getText() + "^"));
        JButton sqrtbtn = new JButton("Sqrt");
        sqrtbtn.setFont(new Font("Arial", Font.PLAIN, 18));
        sqrtbtn.addActionListener(e -> display.setText(display.getText() + "s"));

        Object[] buttons = {
                "7", "8" , "9", clearbtn, "/",
                "4", "5", "6" , backbtn,  "*",
                "1", "2", "3", powerbtn,  "-",
                ".", "0", "=", sqrtbtn,  "+"
        };

        for(Object obj : buttons){
            if(obj == null){
                buttonpanel.add(new JPanel());
            } else if(obj instanceof String){
               JButton button = new JButton((String)obj);
               button.setFont(new Font("Arial", Font.PLAIN, 18));
               button.addActionListener(e -> {
                   String cmd = e.getActionCommand();
                   if(cmd.equals("=")){
                       try{
                           double result = calc.calculateExpression(display.getText());
                           display.setText(String.valueOf(result));
                       }catch(Exception ex){
                           display.setText("Error");
                       }
                   }else {
                       display.setText(display.getText() + cmd);
                   }

               });
               buttonpanel.add(button);
            }else if(obj instanceof JButton){
                buttonpanel.add((JButton)obj);
            }
        }

      /*  for(String text : buttons){
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.PLAIN, 20));
            btn.addActionListener( e -> {
                String cmd = e.getActionCommand();
                if(cmd.equals("=")){
                    try{
                        double result = calc.calculateExpression(display.getText());
                        display.setText(String.valueOf(result));
                    } catch(Exception ex){
                        display.setText("Error");
                    }
                }else {
                    display.setText(display.getText() + cmd);
                }
            });
            buttonpanel.add(btn);
            buttonpanel.add(clearbtn);
            buttonpanel.add(backbtn);
        } */
        frame.add(buttonpanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
