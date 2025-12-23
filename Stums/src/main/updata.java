package main;

import beans.Student;
import function.StudentDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class updata extends JFrame{
    public updata(){
        //窗体设定
        setTitle("更改学生信息");
        setSize(300, 200);
        setLayout(new BorderLayout()); //东南西北布局
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序

        JLabel stuIdLabel = new JLabel("学号：");
        JTextField stuIdField = new JTextField();
        stuIdField.setPreferredSize(new Dimension(200, 30));

        JButton queryButton = new JButton("更改");

        queryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    StudentDAO sd = new StudentDAO();
                    String stuId = stuIdField.getText();
                    Student s = sd.query(stuId);

                    //此赋值为了使catch生效而存在
                    String a = s.getIntroduction();

                    new updata_1(stuId, s);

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
