package main;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class StudentInfoSystem extends JFrame {

    public StudentInfoSystem(){ //构造方法

        setTitle("StumentMS"); //窗口标题

        JPanel jp0 = new JPanel();
        jp0.setLayout(new FlowLayout());

        //创建标题
        JLabel title = new JLabel("  学生信息管理系统  ");
        title.setFont(new Font("黑体", Font.BOLD, 24));
        title.setHorizontalAlignment(JLabel.CENTER); //居中
        jp0.add(title);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10)); //4行1列，行间距和列间距 10 像素
        JButton jb1 = new JButton("添加");
        JButton jb2 = new JButton("删除");
        JButton jb3 = new JButton("更改");
        JButton jb4 = new JButton("查询");

        //按钮大小
        Dimension buttonSize = new Dimension(150, 30);
        jb1.setPreferredSize(buttonSize);
        jb2.setPreferredSize(buttonSize);
        jb3.setPreferredSize(buttonSize);
        jb4.setPreferredSize(buttonSize);

        //页面跳转
        jb1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new insert();
                setVisible(false);
            }
        });
        jb2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new delete();
                setVisible(false);
            }
        });
        jb3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new updata();
                setVisible(false);
            }
        });
        jb4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new query();
                setVisible(false);
            }
        });

        //添加组件
        add(jp0);
        buttonPanel.add(jb1);
        buttonPanel.add(jb2);
        buttonPanel.add(jb3);
        buttonPanel.add(jb4);
        jp0.add(buttonPanel);
        setSize(400, 300);
        setLocationRelativeTo(null); //屏幕中心位置
        setVisible(true); //可见
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//关闭窗体时结束程序
        
    }

//    public static void main(String[] args) {
//        new StudentInfoSystem();
//    }
}