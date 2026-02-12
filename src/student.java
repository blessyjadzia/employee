import java.sql.*;
public class student {
    public static void main(String[] args) throws SQLException
    {
       // class.forName("com.mysql.cj.jdbc.Driver");
        String url="jdbc:mysql://localhost:3306/Project";
        String user_name="root";
        String password="blessyjadzia@300106";
        Connection con=DriverManager.getConnection(url,user_name,password);
       int roll_no=3;
       String Tname="Team-3";
        String sql = "insert into seminar values (?,?)";
       PreparedStatement st = con.prepareStatement(sql);
      st.setInt(1,roll_no);
      st.setString(2,Tname);
      int ans=  st.executeUpdate();
      System.out.println(ans+" row's Affected");
      // ResultSet rs= st.executeQuery(sql);
     //  rs.next();
      // System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
        //while(rs.next()){
        // System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
      //  }
        con.close();
    }
}
// 1. import the package
// 2. load and register the drive
//3.establish the connection
//4.create a statement(statement,prepared statement)
//5. execute the sql query
//6.process the result(using Result Set)
//7. close the connection