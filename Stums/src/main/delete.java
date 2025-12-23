package main;

import function.StudentDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class delete extends JFrame{
    public delete(){
        //窗体设定
        setTitle("删除学生信息");
        setSize(300, 200);
        setLayout(new BorderLayout()); //东南西北布局
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序

        JLabel stuIdLabel = new JLabel("学号：");
        JTextField stuIdField = new JTextField();
        stuIdField.setPreferredSize(new Dimension(200, 30));

        JButton deleteButton = new JButton("删除");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                StudentDAO sd = new StudentDAO();
                String stuId = stuIdField.getText();

                sd.delete(stuId);

                JOptionPane.showMessageDialog(null, "已删除。", "提示", JOptionPane.INFORMATION_MESSAGE);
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

        JPanel massage = new JPanel(new FlowLayout(FlowLayout.CENTER));
        massage.add(stuIdLabel);
        massage.add(stuIdField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        add(massage, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
