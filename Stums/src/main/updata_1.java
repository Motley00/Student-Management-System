package main;

import beans.Student;
import function.StudentDAO;
import function.VerifyID;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class updata_1 extends JFrame{
    public updata_1(String sId, Student ss){
        //窗体设定
        setTitle("更改学生信息");
        setSize(350, 500);
        setLayout(new GridLayout(9, 2));
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序

        JLabel stuIdLabel = new JLabel("        学号：");
        JLabel nameLabel = new JLabel("        姓名：");
        JLabel genderLabel = new JLabel("        性别：");
        JLabel birthLabel = new JLabel("        出生日期：");
        JLabel idCardLabel = new JLabel("        身份证号：");
        JLabel majorLabel = new JLabel("        专业：");
        JLabel clazzLabel = new JLabel("        班级：");
        JLabel introLabel = new JLabel("        自我简介：");

        JTextField stuIdField = new JTextField(ss.getStuId(), 40);
        JTextField nameField = new JTextField(ss.getName(), 40);
        JTextField genderField = new JTextField(ss.getGender(), 40);
        JTextField birthField = new JTextField(ss.getBirthDate(), 40);
        JTextField idCardField = new JTextField(ss.getIdCard(), 40);
        JTextField majorField = new JTextField(ss.getMajor(), 40);
        JTextField clazzField = new JTextField(ss.getClazz(), 40);
        JTextArea introArea = new JTextArea(ss.getIntroduction(),3, 40);

        JButton updataButton = new JButton("更改");
        updataButton.addActionListener(new ActionListener() {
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

                    //更改
                    StudentDAO sd = new StudentDAO();
                    sd.updata(s, sId);

                    //弹窗
                    JOptionPane.showMessageDialog(null, "更改完毕", "提示", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        JButton closeButton = new JButton("关闭");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                System.exit(0); //此代码会关闭整个程序
                //仅关闭当前窗口
                Window window = SwingUtilities.getWindowAncestor(closeButton);
                window.dispose();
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
        add(updataButton); add(closeButton);

    }
}
