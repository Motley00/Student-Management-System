package function;

import beans.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    //添加学生信息
    public void insert(Student student) {
        //打开连接
        DBConnect dbConnect = new DBConnect();
        Connection conn = dbConnect.getConnection();
        //插入信息
        try {
            String sql = "INSERT INTO stuInfo(stuId, name, gender, birthDate, idCard, major, clazz, introduction) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getStuId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getGender());
            ps.setString(4, student.getBirthDate());
            ps.setString(5, student.getIdCard());
            ps.setString(6, student.getMajor());
            ps.setString(7, student.getClazz());
            ps.setString(8, student.getIntroduction());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //关闭连接
        dbConnect.closeConnection(conn);
    }

    //根据学号删除学生信息
    public void delete(String stuId) {
        DBConnect dbConnect = new DBConnect();
        Connection conn = dbConnect.getConnection();

        try {
            String sql = "DELETE FROM StuInfo WHERE stuId=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, stuId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        dbConnect.closeConnection(conn);
    }


    //修改学生信息
    public void updata(Student stu, String stuId) {

        DBConnect dbConnect = new DBConnect();
        Connection conn = dbConnect.getConnection();

        try {
            String sql = "UPDATE StuInfo SET stuId=?, name=?, gender=?, birthDate=?, idCard=?, major=?, clazz=?, introduction=? WHERE stuId=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, stu.getStuId());
            ps.setString(2, stu.getName());
            ps.setString(3, stu.getGender());
            ps.setString(4, stu.getBirthDate());
            ps.setString(5, stu.getIdCard());
            ps.setString(6, stu.getMajor());
            ps.setString(7, stu.getClazz());
            ps.setString(8, stu.getIntroduction());
            ps.setString(9, stuId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        dbConnect.closeConnection(conn);
    }

    //根据学号查询学生信息
    public Student query(String stuId) {
        DBConnect dbConnect = new DBConnect();
        Connection conn = dbConnect.getConnection();

        Student student = null;
        try {
            String sql = "SELECT stuId, name, gender, birthDate, idCard, major, clazz, introduction FROM stuinfo WHERE stuId=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, stuId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String gender = rs.getString("gender");
                String birthDate = rs.getString("birthDate");
                String  idCard = rs.getString("idCard");
                String  major = rs.getString("major");
                String  clazz = rs.getString("clazz");
                String  introduction = rs.getString("introduction");
                student = new Student(stuId, name, gender, birthDate, idCard, major, clazz, introduction);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
//        System.out.println("您查询的学生信息为："+student.getStuId()+" "+student.getName()+" "+student.getGender()+" "+student.getBirthDate()+" "+student.getIdCard()+" "+student.getMajor()+" "+student.getClazz()+" "+student.getIntroduction());

        dbConnect.closeConnection(conn);

        return student;
    }

//    public static void main(String[] args) {
        //test
//        StudentDAO sd = new StudentDAO();
//        Student s = new Student("202306", "妙妙", "女", "2002-09-29", "310101200009299987", "计算机", "一班", "阳光开朗大姐姐");
//        sd.insert(s); //增
//        sd.delete(202306); //删
//        sd.query(202306); //查

//        Student s1 = sd.query(202306); //改
//        sd.updata(s1);
//    }
}


