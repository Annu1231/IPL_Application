/**
 * 
 */
package com.ipl.services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ipl.dao.PlayerDao;
import com.ipl.models.Player;

/**
 Anoop 
 04-Dec-2025 
 3:07:59 pm 

 */
public class PlayerService {

     PlayerDao playerDao;
	public PlayerService() {
		 playerDao = new PlayerDao();
	}

	public List<Player> getAllPlayers() {
    
     List<Player> playerList = playerDao.getAllPlayers();
		return playerList;
	}

	public List<Player> getAllPlayersByTeamName(String teamName) {
	    
	     List<Player> playerList = playerDao.getAllPlayers();
	     
	     List<Player> playerListByTeamName = new ArrayList<Player>();
	     
	     for (Player player : playerList) {
			if(player.getIplTeam().equalsIgnoreCase(teamName))
			{
				playerListByTeamName.add(player);
			}
		}
	     
			return playerListByTeamName;
		}


	public List<Player> getPlayersById(int id) {
		
		List<Player> playerList = playerDao.getAllPlayers();
		
		List<Player> playerById = new ArrayList<Player>();
		
		for (Player player : playerList) {
			if(player.getJerseyNo()==id)
			{
				playerById.add(player);
			}
		}
		return playerById;
	}

	public List<Player> getAllPlayersByCategory(String category) {
		List<Player> playerList = playerDao.getAllPlayers();
		
		List<Player> playerByCategory = new ArrayList<Player>();
		for (Player player : playerList) {
			
			if(player.getCategory().equalsIgnoreCase(category))
			{
				playerByCategory.add(player);
			}
		}
		return playerByCategory;
	}

	
	public List<Player> getPlayerMaxScore() {
		List<Player> playerList = playerDao.getPlayerMaxScore();
		
		return playerList;
	}

	
	public List<Player> getPlayerMaxWickets() {
		
		List<Player> playerList = playerDao.getPlayerMaxWickets();
		
		return playerList;
	}
	
	public boolean updatePlayer(int id, String name, int runs, String team) throws SQLException
	{
		Player p = new Player(id , name, runs, team);
		return playerDao.update(p);
	}
	
	public boolean deletePlayer(int id) throws SQLException
	{
		return playerDao.delete(id);
	}

	
	public Player addPlayer(int id, String name, String category, int runs, String team, double srate, int wicket,
			String country) throws SQLException {
		
		Player p = new Player(id, name, category, runs, team, srate, wicket, country);
		return (Player) playerDao.insert(p);
	}
}
