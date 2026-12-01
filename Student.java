
import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
public class Student extends JFrame implements ActionListener {
    JButton saveButton, closeButton;
    JLabel id, name, gpa;
    JTextField idF, nameF, gpaF;
    OptionWindow option;

    public Student(OptionWindow option) {
        this.option = option;
        setTitle("Add Student");
        setSize(350, 250);
        setLayout(null);

        id = new JLabel("Student ID:");
        id.setBounds(30, 30, 100, 25);
        add(id);

        idF = new JTextField();
        idF.setBounds(130, 30, 150, 25);
        add(idF);

        name = new JLabel("Name:");
        name.setBounds(30, 70, 100, 25);
        add(name);

        nameF = new JTextField();
        nameF.setBounds(130, 70, 150, 25);
        add(nameF);

        gpa = new JLabel("GPA:");
        gpa.setBounds(30, 110, 100, 25);
        add(gpa);

        gpaF = new JTextField();
        gpaF.setBounds(130, 110, 150, 25);
        add(gpaF);

        saveButton = new JButton("Save");
        saveButton.setBounds(40, 160, 100, 30);
        saveButton.addActionListener(this);
        add(saveButton);

        closeButton = new JButton("Close");
        closeButton.setBounds(180, 160, 100, 30);
        closeButton.addActionListener(this);
        add(closeButton);

        option.setEnabled(false);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == closeButton) {

            option.setEnabled(true);
            this.dispose();
        }

        if (e.getSource() == saveButton) {

            String id = idF.getText().trim();
            String name = nameF.getText().trim();
            String gpa = gpaF.getText().trim();

            if (id.isEmpty() || name.isEmpty() || gpa.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter all student information.");
                return;
            }

            File file = new File("src/students.txt");

            try {

                boolean found = false;

                if (file.exists()) {

                    Scanner input = new Scanner(file);

                    while (input.hasNextLine()) {

                        String[] student = input.nextLine().split(",");

                        if (student[0].trim().equals(id)) {
                            found = true;
                            break;
                        }
                    }

                    input.close();
                }

                if (found) {

                    JOptionPane.showMessageDialog(this,
                            "Student ID already exists.");
                    return;
                }

                FileWriter fw = new FileWriter(file, true);

                fw.write(id + "," + name + "," + gpa + "\n");

                fw.close();

                JOptionPane.showMessageDialog(this,
                        "Student saved successfully.");

                idF.setText("");
                nameF.setText("");
                gpaF.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Could not save student information.");
            }
        }
    }
}
