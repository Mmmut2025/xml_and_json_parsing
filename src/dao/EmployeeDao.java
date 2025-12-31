package dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDao {
	public static void saveData(String id , String name , String age , String position , String salary) {
		String query = "insert into employee values(?,?,?,?,?)";
		
		try {
			PreparedStatement statement = MyConnection.getMyConnection().prepareStatement(query);
			statement.setInt(1, Integer.parseInt(id));
			statement.setString(2, name);
			statement.setInt(3, Integer.parseInt(age));
			statement.setString(4, position);
			statement.setDouble(5, Double.parseDouble(salary));
			
			int row = statement.executeUpdate();
			
			if(row > 0) {
				System.out.println("data saved successfully in database");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
