package main;

import beans.Student;
import function.StudentDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class query extends JFrame {
    public query(){
        //窗体设定
        setTitle("查询学生信息");
        setSize(300, 200);
        setLayout(new BorderLayout()); //东南西北布局
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序

        JLabel stuIdLabel = new JLabel("学号：");
        JTextField stuIdField = new JTextField();
        stuIdField.setPreferredSize(new Dimension(200, 30));

        JButton queryButton = new JButton("查询");

        queryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    StudentDAO sd = new StudentDAO();
                    String stuId = stuIdField.getText();

                    Student s = sd.query(stuId);

                    JOptionPane.showMessageDialog(null, "您要查询的学生信息为：" + s.getStuId() + " " + s.getName() + " " + s.getGender() + " " + s.getBirthDate() + " " + s.getIdCard() + " " + s.getMajor() + " " + s.getClazz() + " " + s.getIntroduction(), "提示", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception exception){
                    JOptionPane.showMessageDialog(null, "查无此人，请检查。", "提示", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        JButton backButton = new JButton("上一级");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new StudentInfoSystem();
                setVisible(false);
            }
        });

        //查询框面板
        JPanel massage = new JPanel(new FlowLayout(FlowLayout.CENTER));
        massage.add(stuIdLabel);
        massage.add(stuIdField);

        //按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(queryButton);
        buttonPanel.add(backButton);

        add(massage, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

    }
}
