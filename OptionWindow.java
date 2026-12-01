
import javax.swing.*;
import java.awt.event.*;
public class OptionWindow extends JFrame implements ActionListener {
    JButton addButton, searchButton;
    public OptionWindow() {
        setTitle("Student Mental Health System");
        setSize(350, 200);
        setLayout(null);

        addButton = new JButton("Add Student");
        addButton.setBounds(50, 40, 120, 30);
        addButton.addActionListener(this);
        add(addButton);

        searchButton = new JButton("Search Student");
        searchButton.setBounds(180, 40, 130, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            Student add = new Student(this);

        }
        if (e.getSource() == searchButton) {
            SearchStudent search = new SearchStudent(this);

        }
    }
}

