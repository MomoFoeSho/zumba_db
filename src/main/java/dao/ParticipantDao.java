package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Participant;

public class ParticipantDao {

	public void insert(Participant p) throws SQLException { // Implementation for inserting a participant into the database
		String sql = "INSERT INTO participants(name, phone, email, bid) VALUES (?, ?, ?, ?)";
		
		try (Connection c = Db.getConnection(); // Get a connection to the database
				PreparedStatement ps =  c.prepareStatement(sql)) { // Prepare the SQL statement
			
			ps.setString(1,  p.getName());
			ps.setString(2,  p.getPhone());
			ps.setString(3,  p.getEmail());
			
			if (p.getBid() == null) ps.setNull(4,  Types.INTEGER);
			
			else ps.setInt(4, p.getBid());
			
			ps.executeUpdate(); // Execute the insert statement
		}
	}
	
	public void update(Participant p) throws SQLException { // Implementation for updating a participant in the database
		String sql = "UPDATE participants SET name = ?, phone = ?, email = ?, bid = ? WHERE pid = ?";
		
		try (Connection c = Db.getConnection(); // Get a connection to the database
				PreparedStatement ps = c.prepareStatement(sql)) { // Prepare the SQL statement
			
			ps.setString(1, p.getName());
			ps.setString(2, p.getPhone());
			ps.setString(3, p.getEmail());
			
			if (p.getBid() == null) ps.setNull(4, Types.INTEGER);
			
				else ps.setInt(4, p.getBid());
			
			ps.setInt(5, p.getPid()); // Set the participant ID for the WHERE clause
			
			ps.executeUpdate(); // Execute the update statement
		}
	}
	
    public void delete(int pid) throws SQLException { // Implementation for deleting a participant from the database
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM participants WHERE pid=?")) { // Get a connection to the database and prepare the SQL statement
            ps.setInt(1, pid); // Set the participant ID to delete
            ps.executeUpdate();
        }
    }

    public Participant findById(int pid) throws SQLException { // Implementation for finding a participant by ID
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM participants WHERE pid=?")) { // Get a connection to the database and prepare the SQL statement
            ps.setInt(1, pid); // Set the participant ID to find
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) { // Check if a participant with the given ID exists
                    Participant p = new Participant(); // Create a new Participant object
                    p.setPid(rs.getInt("pid")); 
                    p.setName(rs.getString("name"));
                    p.setPhone(rs.getString("phone"));
                    p.setEmail(rs.getString("email"));
                    int bid = rs.getInt("bid");
                    p.setBid(rs.wasNull() ? null : bid);
                    return p;
                }
            }
        }
        return null; // Return null if no participant with the given ID is found
    }

    public List<Participant> findAll() throws SQLException { // Implementation for finding all participants in the database
        List<Participant> list = new ArrayList<>(); // Create a list to hold the participants
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM participants ORDER BY pid DESC"); // Get a connection to the database and prepare the SQL statement
             ResultSet rs = ps.executeQuery()) { // Execute the query to get all participants
            while (rs.next()) { // Iterate through the result set
                Participant p = new Participant(); // Create a new Participant object
                p.setPid(rs.getInt("pid"));
                p.setName(rs.getString("name"));
                p.setPhone(rs.getString("phone"));
                p.setEmail(rs.getString("email"));
                int bid = rs.getInt("bid");
                p.setBid(rs.wasNull() ? null : bid);
                list.add(p); // Add the participant to the list
            }
        }
        return list; // Return the list of participants
    }
}
