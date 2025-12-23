package function;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    public static void main(String[] args) {
        DBConnect d = new DBConnect();
        d.getConnection();
        d.closeConnection(d.getConnection());
    }

    //数据库连接方法
    public Connection getConnection() {
        String driver = "com.mysql.jdbc.Driver"; //固定写法
        String url = "jdbc:mysql://localhost:3306/stums?serverTimezone=UTC&useUnicode=true&characterEncoding=utf-8";
        //url：jdbc:mysql:(固定) // 主机名 : 数据库端口 / 数据库name ？ 世界统一时间 & 是否使用Unicode字符集(true) & 字符编码utf-8

        //数据库连接对象
        Connection conn = null;

        //检查驱动
        try{
            //加载驱动
            Class.forName(driver);
        }catch (java.lang.ClassNotFoundException e){
            System.out.println("驱动程序未配置成功。");
        }
        //检查连接
        try{
            conn = DriverManager.getConnection(url,"root","123456");
//            System.out.println("数据库连接成功。");
            return conn;
        }catch(Exception e){
            System.out.println("数据库连接失败。");
        }
        return null;
    }

    //数据库连接关闭方法
    public void closeConnection(Connection conn) {
        try {
            if (conn != null) {
                conn.close();
//                System.out.println("数据库已关闭");
            }
        } catch (SQLException e) {
            System.out.println("关闭连接失败！");
            e.printStackTrace();
        }
    }
}