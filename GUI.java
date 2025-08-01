import javax.swing.*;
import java.sql.*;

public class Main extends JFrame{
    JLabel lrollno, lname, laddress, lgender, lcontact, lclass, lsubject;
    JTextField rollno, name, address, contact;
    JRadioButton male, female, other;
    JCheckBox javaBox, cBox, pythonBox, jsBox;
    JButton save, update, delete, show, first, next, prev, last;
    ButtonGroup genderGroup;
    Connection conn;

    Main() {
    	super("Student Information Form");

        setLayout(null);

        lrollno = new JLabel("Roll No:");
        lname = new JLabel("Name:");
        laddress = new JLabel("Address:");
        lgender = new JLabel("Gender:");
        lcontact = new JLabel("Contact:");
        lsubject = new JLabel("Subjects:");
        
        rollno = new JTextField();
        name = new JTextField();
        address = new JTextField();
        contact = new JTextField();

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        javaBox = new JCheckBox("Java");
        cBox = new JCheckBox("C");
        pythonBox = new JCheckBox("Python");
        jsBox = new JCheckBox("JavaScript");

        save = new JButton("Save");
        update = new JButton("Update");
        delete = new JButton("Delete");
        show = new JButton("Show");

        first = new JButton("First");
        next = new JButton("Next");
        prev = new JButton("Previous");
        last = new JButton("Last");

        lrollno.setBounds(30, 30, 100, 25);
        rollno.setBounds(150, 30, 150, 25);

        lname.setBounds(30, 70, 100, 25);
        name.setBounds(150, 70, 150, 25);

        laddress.setBounds(30, 110, 100, 25);
        address.setBounds(150, 110, 150, 25);

        lgender.setBounds(30, 150, 100, 25);
        male.setBounds(150, 150, 70, 25);
        female.setBounds(230, 150, 80, 25);
        other.setBounds(320, 150, 70, 25);

        lcontact.setBounds(30, 190, 100, 25);
        contact.setBounds(150, 190, 150, 25);

        lsubject.setBounds(30, 230, 100, 25);
        javaBox.setBounds(150, 230, 70, 25);
        cBox.setBounds(230, 230, 50, 25);
        pythonBox.setBounds(290, 230, 80, 25);
        jsBox.setBounds(380, 230, 100, 25);

        save.setBounds(30, 280, 80, 30);
        update.setBounds(120, 280, 80, 30);
        delete.setBounds(210, 280, 80, 30);
        show.setBounds(300, 280, 80, 30);

        first.setBounds(30, 330, 80, 30);
        prev.setBounds(120, 330, 80, 30);
        next.setBounds(210, 330, 80, 30);
        last.setBounds(300, 330, 80, 30);

        add(lrollno); add(rollno);
        add(lname); add(name);
        add(laddress); add(address);
        add(lgender); add(male); add(female); add(other);
        add(lcontact); add(contact);
        add(lsubject); add(javaBox); add(cBox); add(pythonBox); add(jsBox);
        add(save); add(update); add(delete); add(show);
        add(first); add(prev); add(next); add(last);

        setSize(550, 450);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new Main();
    }
}
