/**
 * 
 */
package com.ipl.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import com.ipl.models.Player;
import com.ipl.services.PlayerService;

/**
 Anoop 
 04-Dec-2025 
 2:48:41 pm 

 */
public class PlayerController {
	
	PlayerService playerService;
   
	public PlayerController() {
		playerService = new PlayerService();
	}

	public List<Player> getAllPlayers()
	{
		
		List<Player> playerList = playerService.getAllPlayers();
		return playerList;
	}

	public List<Player> getPlayersById(int id)
	{
		
		List<Player> playerList = playerService.getPlayersById(id);
		return playerList;
	}

	public List<Player> getAllPlayersByTeamName(String teamName)
	{

		List<Player> playerList = playerService.getAllPlayersByTeamName(teamName);
		return playerList;
	}
	
	public List<Player> getAllPlayersByCategory(String category)
	{
		List<Player> playerList = playerService.getAllPlayersByCategory(category);
		return playerList;
	}
	
	public List<Player> getPlayerMaxScore()
	{
		List<Player> playerList = playerService.getPlayerMaxScore();
		return playerList;
	}

	public List<Player> getPlayerMaxWickets()
	{
		List<Player> playerList = playerService.getPlayerMaxWickets();
		return playerList;
	}

	public boolean updatePlayer(int id, String name, int runs, String team) throws SQLException 
	{
	
		return playerService.updatePlayer(id, name, runs, team);
	}
	
	public boolean deletePlayer(int id) throws SQLException
	{
		return playerService.deletePlayer(id);
	}

	
	public Player insert(int id, String name, String category, int runs, String team, double srate, int wicket,
			String country) throws SQLException {
		
		return playerService.addPlayer(id, name, category, runs, team, srate, wicket, country);
		
	}
}
