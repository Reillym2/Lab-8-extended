
import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
public class SearchStudent extends JFrame implements ActionListener {
    JButton searchButton, updateButton, closeButton;
    JTextField idF, nameF, gpaF;
    JLabel id, name, gpa;
    OptionWindow option;
    String searchedID = "";

    public SearchStudent(OptionWindow option) {
        this.option = option;
        setTitle("Search Student");
        setSize(350, 300);
        setLayout(null);

        id = new JLabel("Student ID:");
        id.setBounds(30, 30, 100, 25);
        add(id);

        idF = new JTextField();
        idF.setBounds(130, 30, 150, 25);
        add(idF);

        searchButton = new JButton("Search");
        searchButton.setBounds(100, 70, 120, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        name = new JLabel("Name:");
        name.setBounds(30, 120, 100, 25);
        add(name);

        nameF = new JTextField();
        nameF.setBounds(130, 120, 150, 25);
        add(nameF);

        gpa = new JLabel("GPA:");
        gpa.setBounds(30, 160, 100, 25);
        add(gpa);

        gpaF = new JTextField();
        gpaF.setBounds(130, 160, 150, 25);
        add(gpaF);

        updateButton = new JButton("Update");
        updateButton.setBounds(40, 210, 100, 30);
        updateButton.addActionListener(this);
        add(updateButton);

        closeButton = new JButton("Close");
        closeButton.setBounds(180, 210, 100, 30);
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

        if (e.getSource() == searchButton) {

            String id = idF.getText().trim();

            try {

                Scanner input = new Scanner(new File("src/students.txt"));
                boolean found = false;

                while (input.hasNextLine()) {

                    String[] student = input.nextLine().split(",");

                    if (student[0].trim().equals(id)) {

                        nameF.setText(student[1].trim());
                        gpaF.setText(student[2].trim());

                        searchedID = id;
                        found = true;
                        break;
                    }
                }

                input.close();

                if (!found) {
                    JOptionPane.showMessageDialog(this,
                            "Student not found.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Could not read students.txt");
            }
        }

        if (e.getSource() == updateButton) {

            String id = idF.getText().trim();
            String name = nameF.getText().trim();
            String gpa = gpaF.getText().trim();

            if (!id.equals(searchedID)) {
                JOptionPane.showMessageDialog(this,
                        "Search for the student first.");
                return;
            }

            try {

                Scanner input = new Scanner(new File("src/students.txt"));
                ArrayList<String> students = new ArrayList<>();

                while (input.hasNextLine()) {

                    String line = input.nextLine();
                    String[] student = line.split(",");

                    if (student[0].trim().equals(id)) {
                        line = id + "," + name + "," + gpa;
                    }

                    students.add(line);
                }

                input.close();

                FileWriter fw = new FileWriter("src/students.txt");

                for (String student : students) {
                    fw.write(student + "\n");
                }

                fw.close();

                JOptionPane.showMessageDialog(this,
                        "Student updated.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Could not update students.txt");
            }
        }
    }
}

