package main;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class login extends JFrame{
    String user = "admin";
    String password = "123456";

    public login() {
        setTitle("系统登录");
        setSize(400, 250);
        setLocationRelativeTo(null); //居中
        setDefaultCloseOperation(EXIT_ON_CLOSE); //关闭时终止程序

        JLabel welcomeLabel = new JLabel("尊敬的管理员：");
        welcomeLabel.setFont(new Font("黑体", Font.BOLD, 24));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER); //居中

        JLabel usernameLabel = new JLabel("        用户名:");
        JLabel passwordLabel = new JLabel("        密码:");

        JTextField usernameTextField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);

        JButton loginButton = new JButton("登录");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String un = usernameTextField.getText();
                String pw = new String(passwordField.getPassword());

                if(un.equals(user) && pw.equals(password)){
                    new StudentInfoSystem();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "用户名或密码错误", "提示", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        JButton closeButton = new JButton("关闭");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(welcomeLabel);
        panel.add(new JLabel("")); //占位，排版所需
        panel.add(usernameLabel);
        panel.add(usernameTextField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(closeButton);

        add(panel);
        setVisible(true);
    }


    public static void main(String[] args) {
        new login();
    }
}
