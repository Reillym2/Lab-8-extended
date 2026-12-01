
import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.util.Scanner;

public class Button extends JFrame implements ActionListener {

    JLabel username, password;
    JTextField usernameF, passwordF;
    JButton button;

    public Button() {

        setTitle("Login Form");
        setSize(350, 250);
        setLayout(null);

        username = new JLabel("Username:");
        username.setBounds(40, 30, 100, 25);
        add(username);

        usernameF = new JTextField();
        usernameF.setBounds(130, 30, 150, 25);
        add(usernameF);

        password = new JLabel("Password:");
        password.setBounds(40, 70, 100, 25);
        add(password);

        passwordF = new JTextField();
        passwordF.setBounds(130, 70, 150, 25);
        add(passwordF);

        button = new JButton("Login");
        button.setBounds(110, 120, 100, 30);
        button.addActionListener(this);
        add(button);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = usernameF.getText();
        String pass = passwordF.getText();

        try {

            Scanner input = new Scanner(new File("src/users.txt"));

            input.nextLine();

            while (input.hasNextLine()) {

                String[] account = input.nextLine().split(",");

                User user = new User(account[0].trim(),
                        account[1].trim());

                if (name.equals(user.username) &&
                        pass.equals(user.password)) {
                    input.close();
                    OptionWindow option = new OptionWindow();
                    this.dispose();
                    return;
                }
            }
            input.close();
            JOptionPane.showMessageDialog(this,
                    "Incorrect Username or Password, try again!");
        } catch (Exception ex) {
            System.out.println("Could not read users.txt");
        }
    }
}

