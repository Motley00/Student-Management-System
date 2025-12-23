package main;

import beans.Student;
import function.StudentDAO;
import function.VerifyID;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class insert extends JFrame {
    public insert(){
        //窗体设定
        setTitle("添加学生信息");
        setSize(350, 500);
        setLayout(new GridLayout(9, 2));
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序

        JLabel stuIdLabel = new JLabel("        学号：");
        JLabel nameLabel = new JLabel("        姓名：");
        JLabel genderLabel = new JLabel("        性别：");
        JLabel birthLabel = new JLabel("        出生日期：");
        JLabel idCardLabel = new JLabel("        身份证号：");
        JLabel majorLabel = new JLabel("        专业：");
        JLabel clazzLabel = new JLabel("        班级：");
        JLabel introLabel = new JLabel("        自我简介：");

        JTextField stuIdField = new JTextField(40);
        JTextField nameField = new JTextField(40);
        JTextField genderField = new JTextField(40);
        JTextField birthField = new JTextField(40);
        JTextField idCardField = new JTextField(40);
        JTextField majorField = new JTextField(40);
        JTextField clazzField = new JTextField(40);
        JTextArea introArea = new JTextArea(3, 40);

        JButton addButton = new JButton("添加");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //赋值
                String stuId = stuIdField.getText();
                String name = nameField.getText();
                String gender = genderField.getText();
                String birthDate = birthField.getText();
                String idCard = idCardField.getText();
                String major = majorField.getText();
                String clazz = clazzField.getText();
                String introduction = introArea.getText();
                Student s = new Student(stuId, name, gender, birthDate, idCard, major, clazz, introduction);

                //身份证校验
                VerifyID verify = new VerifyID();
                if(!verify.Verify(s.getIdCard())){
                    JOptionPane.showMessageDialog(null, "请检查身份证", "提示", JOptionPane.INFORMATION_MESSAGE);
                } else {

                    //添加
                    StudentDAO sd = new StudentDAO();
                    sd.insert(s);

                    //弹窗
                    JOptionPane.showMessageDialog(null, "添加完成", "提示", JOptionPane.INFORMATION_MESSAGE);

                    //清空文本框
                    stuIdField.setText("");
                    nameField.setText("");
                    genderField.setText("");
                    birthField.setText("");
                    idCardField.setText("");
                    majorField.setText("");
                    clazzField.setText("");
                    introArea.setText("");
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

        add(stuIdLabel); add(stuIdField);
        add(nameLabel); add(nameField);
        add(genderLabel); add(genderField);
        add(birthLabel); add(birthField);
        add(idCardLabel); add(idCardField);
        add(majorLabel); add(majorField);
        add(clazzLabel); add(clazzField);
        add(introLabel); add(introArea);
        add(addButton);add(backButton);
    }



}
