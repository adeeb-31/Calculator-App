import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;
public class Calculator {

    int boardWidth=360;
    int boardHieght=540;
    Color customLightGrey=new Color(212,212,210);
    Color customDarkGrey=new Color(80,80,80);
    Color customBlack=new Color(28,28,28);
    Color customOrange=new Color(255,149,0);

     String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%","√"};


    JFrame frame=new JFrame("Calculator");
    JLabel displayLable=new JLabel();
    JPanel displayPanel=new JPanel();
    JPanel buttonsPanel=new JPanel();

    // A+B,A-B,A*B,A/B
    String A="0";
    String operator=null;
    String B=null;

    Calculator(){
        //frame.setVisible(true);
        frame.setSize(boardWidth,boardHieght);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLable.setBackground(customBlack);
        displayLable.setForeground(Color.white);
        displayLable.setFont(new Font("Arial",Font.PLAIN,80));
        displayLable.setHorizontalAlignment(JLabel.RIGHT);
        displayLable.setText("0");
        displayLable.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLable);
        frame.add(displayPanel,BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for(int i=0;i<buttonValues.length;i++){

            JButton button=new JButton();
            String buttonValue=buttonValues[i];
            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGrey);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else{
                button.setBackground(customDarkGrey);
                button.setForeground(Color.white);
            }
            buttonsPanel.add(button);

            button.addActionListener(new ActionListener(){

                public void actionPerformed(ActionEvent e){
                    JButton button=(JButton) e.getSource();
                    String buttonVAlue=button.getText();

                    if(Arrays.asList(rightSymbols).contains(buttonValue)){

                        if(buttonVAlue=="="){
                            
                            if(A!=null){
                                B=displayLable.getText();
                                double numA=Double.parseDouble(A);
                                double numB=Double.parseDouble(B);

                                if(operator=="+"){
                                    displayLable.setText(removeZeroDecimal(numA+numB));
                                }
                                else if(operator=="-"){
                                     displayLable.setText(removeZeroDecimal(numA-numB));
                                }
                                else if(operator=="×"){
                                     displayLable.setText(removeZeroDecimal(numA*numB));
                                }
                                else if(operator=="÷"){
                                     displayLable.setText(removeZeroDecimal(numA/numB));

                                }
                            }

                        }
                        else if("+-×÷".contains(buttonVAlue)){

                            if(operator==null){
                                A=displayLable.getText();
                                displayLable.setText("0");
                                B="0";
                            }
                            operator=buttonVAlue;
                        }

                    }
                    else if(Arrays.asList(topSymbols).contains(buttonValue) || buttonValue.equals("√")){
                        if(buttonValue=="AC"){
                            clearAll();
                            displayLable.setText("0");

                        }
                        else if(buttonValue=="+/-"){
                            double numDisplay=Double.parseDouble(displayLable.getText());
                            numDisplay*=-1;
                            displayLable.setText(removeZeroDecimal(numDisplay));

                        }
                        else if(buttonValue=="%"){
                                double numDisplay=Double.parseDouble(displayLable.getText());
                            numDisplay/=100;
                            displayLable.setText(removeZeroDecimal(numDisplay));

                        }
                        else if(buttonVAlue.equals("√")){
                              double numDisplay=Double.parseDouble(displayLable.getText());
                              if(numDisplay < 0){
                                displayLable.setText("Invalid Input");
                            } 
                         else {
                            numDisplay=Math.sqrt(numDisplay);
                            displayLable.setText(removeZeroDecimal(numDisplay));
                        }
                        }

                    }
                    else{//digits or decimal

                        if(buttonVAlue=="."){
                            if(!displayLable.getText().contains(buttonVAlue)){
                                displayLable.setText(displayLable.getText()+buttonVAlue);
                                
                            }

                        }
                        else if("0123456789".contains(buttonValue)){
                            if(displayLable.getText()=="0"){
                                displayLable.setText(buttonVAlue);
                            }
                            else{
                                displayLable.setText(displayLable.getText()+buttonVAlue);
                            }
                        }
                    }
                }

            });
            frame.setVisible(true);
        }     
    }
    void clearAll(){
        A="0";
        operator=null;
        B=null;
    }
    String removeZeroDecimal(double numDisplay){
        if(numDisplay % 1 ==0){
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }
}
