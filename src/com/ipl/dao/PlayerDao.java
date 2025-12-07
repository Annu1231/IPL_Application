/**
 * 
 */
package com.ipl.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ipl.dto.DBConnector;
import com.ipl.models.Player;

/**
 Anoop 
 04-Dec-2025 
 3:11:21 pm 

 */
public class PlayerDao {

	Connection con;
	Statement st;
	ResultSet rs;
	String query;
	List<Player> playerList;
	
	public PlayerDao()
	{
		con = DBConnector.getDbConnection();
		playerList = new ArrayList<>();
	}
	public List<Player> getAllPlayers() {
		try {
			st= con.createStatement();
			query= "select * from players";
			rs = st.executeQuery(query);
			
			while(rs.next())
			{
				Player player = new Player();
				
				player.setJerseyNo(rs.getInt(1));
				player.setName(rs.getString(2));
				player.setCategory(rs.getString(3));
				player.setRuns(rs.getInt(4));
				player.setIplTeam(rs.getString(5));
				player.setStrikeRate(rs.getDouble(6));
				player.setWickets(rs.getInt(7));
				player.setCountry(rs.getString(8));
				
				playerList.add(player);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return playerList;
	}
	

	public List<Player> getPlayerMaxScore() {
		try {
			st= con.createStatement();
			query= "Select * FROM players WHERE runs=(select  MAX(runs) from players)";
			rs = st.executeQuery(query);
			
			while(rs.next())
			{
				Player player = new Player();
				
				player.setJerseyNo(rs.getInt(1));
				player.setName(rs.getString(2));
				player.setCategory(rs.getString(3));
				player.setRuns(rs.getInt(4));
				player.setIplTeam(rs.getString(5));
				player.setStrikeRate(rs.getDouble(6));
				player.setWickets(rs.getInt(7));
				player.setCountry(rs.getString(8));
				
				playerList.add(player);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return playerList;
	}
	
	public List<Player> getPlayerMaxWickets() {
		try {
			st= con.createStatement();
			query= "Select * FROM players WHERE wicket=(select  MAX(wicket) from players)";
			rs = st.executeQuery(query);
			
			while(rs.next())
			{
				Player player = new Player();
				
				player.setJerseyNo(rs.getInt(1));
				player.setName(rs.getString(2));
				player.setCategory(rs.getString(3));
				player.setRuns(rs.getInt(4));
				player.setIplTeam(rs.getString(5));
				player.setStrikeRate(rs.getDouble(6));
				player.setWickets(rs.getInt(7));
				player.setCountry(rs.getString(8));
				
				playerList.add(player);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return playerList;
	}
	
	 public boolean update(Player p) throws SQLException {
		String sql = "UPDATE players SET name = ?, runs = ?,  team= ? WHERE jnum = ?";
		try (Connection con = DBConnector.getDbConnection();
		PreparedStatement ps = con.prepareStatement(sql)) {
		ps.setString(1, p.getName());
		ps.setInt(2, p.getRuns());
		ps.setString(3, p.getIplTeam());
		ps.setInt(4, p.getJerseyNo());
		int rows = ps.executeUpdate();
		return rows > 0;
		}
		}
	 
	 public boolean delete(int jnum) throws SQLException {
		 String query = "Delete FROM players WHERE jnum= ?";
		 try(Connection con = DBConnector.getDbConnection();
				PreparedStatement ps = con.prepareStatement(query))
		 {
			 ps.setInt(1, jnum);
			 int rows = ps.executeUpdate();
			 return rows > 0;
		 }
		 
	 }
	 
	 public Object insert(Player p) throws SQLException {
		
		 String query = "INSERT INTO players (jnum , name, category, runs, team, srate, wicket, country) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		 try(Connection con = DBConnector.getDbConnection();
				 PreparedStatement ps= con.prepareStatement(query))
				 {
			     ps.setInt(1, p.getJerseyNo());
			     ps.setString(2, p.getName());
			     ps.setString(3, p.getCategory());
			     ps.setInt(4, p.getRuns());
			     ps.setString(5, p.getIplTeam());
			     ps.setDouble(6, p.getStrikeRate());
			     ps.setInt(7, p.getWickets());
			     ps.setString(8, p.getCountry());
			     
			     ps.executeUpdate();
				 }
		return p;
	 }
}
