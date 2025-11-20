package bankManagement.system;

import javax.swing.*;
import java.awt.*;

import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener{

    JTextField pan,aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;

    JComboBox religion,category,occupation,income,education;
    String formno;

    SignupTwo(String formno){
        this.formno = formno;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2 ");

        JLabel additionalDetails = new JLabel("Page 2: Additional Details ");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);

        //Name
        JLabel Religion = new JLabel("Religion : ");
        Religion.setFont(new Font("Raleway",Font.BOLD,20));
        Religion.setBounds(100,140,100,30);
        add(Religion);

        String valReligion[] ={"Hindu", "Muslim", "Sikh", "Christian"};
         religion = new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.white);
        add(religion);

        //Category
        JLabel Category = new JLabel("Category  : ");
        Category.setFont(new Font("Raleway",Font.BOLD,20));
        Category.setBounds(100,190,200,30);
        add(Category );

        String valcategory [] ={"General","obc","SC","ST","Other"};
         category =new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.white);
        add(category);

        //Income
        JLabel Income=new JLabel("Income : ");
        Income.setFont(new Font("Raleway",Font.BOLD,20));
        Income.setBounds(100,240,200,30);
        add(Income);

        String incomecategory [] ={"Null","< 1,50,000","< 2,50,000","< 5,00,00","Upto 10,00,000"};
        income =new JComboBox(incomecategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.white);
        add(income);

        //Education--- Qualification----------********
        JLabel Education =new JLabel("Educational");
        Education.setFont(new Font("Raleway",Font.BOLD,20));
        Education.setBounds(100,290,200,30);
        add(Education);

        JLabel qualification =new JLabel("Qualification :");
        qualification.setFont(new Font("Raleway",Font.BOLD,20));
        qualification.setBounds(100,315,200,30);
        add(qualification);

        String educationvalue [] ={"Non-Graduate","Graduate","Post-Graduation","Doctrate","Others"};
        education =new JComboBox(educationvalue);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.white);
        add(education);

        //Occupation --------*****
        JLabel occupa  = new JLabel ("Occupation : ");
        occupa.setFont(new Font("Raleway",Font.BOLD,20));
        occupa.setBounds(100,390,200,30);
        add(occupa);

        String occupationvalue [] ={"Salaried","Self-Employed","Bussiness","Student","Restired","Others"};
        occupation =new JComboBox(occupationvalue);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.white);
        add(occupation);

        //Pan-details
        JLabel pancard = new JLabel ("Pan Number  : ");
        pancard.setFont(new Font("Raleway",Font.BOLD,20));
        pancard.setBounds(100,440,200,30);
        add(pancard);

        pan = new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);


        //aadharcard
        JLabel aadharcard=new JLabel("Aadhar Number: ");
        aadharcard.setFont(new Font("Raleway",Font.BOLD,20));
        aadharcard.setBounds(100,490,200,30);
        add(aadharcard);

        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        aadhar.setBounds(300,490,400,30);
        add(aadhar);

        //Senior
        JLabel Senior =new JLabel("Senior Citizen : ");
        Senior.setFont(new Font("Raleway",Font.BOLD,20));
        Senior.setBounds(100,540,200,30);
        add(Senior);

        syes= new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.white);
        add(syes);

        sno= new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.white);
        add(sno);

        ButtonGroup seniorgroup = new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);

        //Existing Account
        JLabel pincode =new JLabel("Exisiting Accounts :");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

        eyes= new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.white);
        add(eyes);

        eno= new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.white);
        add(eno);

        ButtonGroup existinggroup = new ButtonGroup();
        existinggroup.add(eyes);
        existinggroup.add(eno);

        //button
        next =new JButton("Next");
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.white);
        setSize(850 ,800);
        setLocation(350,10);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){

        String sreligion =(String) religion.getSelectedItem();
        String scategory =(String) category.getSelectedItem();
        String sincome =(String) income.getSelectedItem();
        String seducation=(String) education.getSelectedItem();
        String soccupation=(String) occupation.getSelectedItem();

        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen ="Yse";
        }else if(sno.isSelected()){
            seniorcitizen ="No";
        }

        String existingaccount = null;
        if(eyes.isSelected()){
            existingaccount="Yes";
        }else if(eno.isSelected()){
            existingaccount="No";
        }

        String span =pan.getText();
        String saadhar = aadhar.getText();

        //validation if name is empty message is shown
        //puyying values in databases
        try{
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);

                //signup3 object
            setVisible(false);
            new SignupThree(formno).setVisible(true);
        }catch (Exception e){
            System.out.println(e);
        }


    }

    public static void main(String [] args){
        new SignupTwo("");
    }
}
