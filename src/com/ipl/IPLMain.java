/**
 * 
 */
package com.ipl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.ipl.controller.PlayerController;
import com.ipl.models.Player;

/**
 Anoop 
 04-Dec-2025 
 11:08:42 am 

 */
public class IPLMain {

	public static void main(String[] args) throws SQLException, InterruptedException {
		
		System.out.println("***********Welcome to IPL********************");
		PlayerController pc =new PlayerController();

		 Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n===== IPL MENU =====");
	            System.out.println("1. Insert Player Details");
	            System.out.println("2. Update Player Details");
	            System.out.println("3. Delete Player Details");
	            System.out.println("4. Select AllPlayer");
	            System.out.println("5. Select AllPlayer By Team Name");
	            System.out.println("6. Select AllPlayer By Jercy Number");
	            System.out.println("7. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {

	            case 1:
	                System.out.print("Enter ID: ");
	                int id1 = sc.nextInt();
	                System.out.print("Enter Name: ");
	                String name2 = sc.next();
	                System.out.print("Enter Category: ");
	                String category = sc.next();
	                System.out.print("Enter Runs: ");
	                int score = sc.nextInt();
	                System.out.print("Enter Team Name: ");
	                String team1 = sc.next();
	                System.out.print("Enter Strike Rate: ");
	                double srate = sc.nextDouble();
	                System.out.print("Enter Wickets: ");
	                int wicket = sc.nextInt();
	                System.out.print("Enter Country: ");
	                String country = sc.next();
	                pc.insert(id1, name2, category, score, team1, srate, wicket, country);
	                System.out.println();
	                System.out.println("Inserted Successfully..!");
	                Thread.sleep(2000);
	                break;
	                
	            case 2:
	                System.out.print("Enter ID to Update: ");
	                int id = sc.nextInt();
	                System.out.print("Enter New Name: ");
	                String name = sc.next();
	                System.out.print("Enter New Runs: ");
	                int runs = sc.nextInt();
	                System.out.print("Enter New Team Name: ");
	                String team = sc.next();
	                pc.updatePlayer(id, name, runs, team);
	                System.out.println("Updated Successfully..!");
	                Thread.sleep(2000);
	                break;
	                
	            case 3:
	                System.out.print("Enter ID to Delete: ");
	                int did = sc.nextInt();
	                pc.deletePlayer(did);
	                System.out.println("Deleted Successfully..!");
	                Thread.sleep(2000);
	                break;
	                
	            case 4:
	               List<Player> player =  pc.getAllPlayers();
	               player.forEach(System.out::println);
	               Thread.sleep(2000);
	                break;
	                
	            case 5:
	            	   System.out.println("Enterd Team Name: ");
	            	   String name1 = sc.next();
		               List<Player> player1 =  pc.getAllPlayersByTeamName(name1);
		               player1.forEach(System.out::println);
		               Thread.sleep(2000);
		                break;
	                
	            case 6:
	            	   System.out.println("Enterd Jercy Number: ");
	            	   int jnum = sc.nextInt();
		               List<Player> player2 =  pc.getPlayersById(jnum);
		               player2.forEach(System.out::println);
		               Thread.sleep(2000);
		                break;
		                
	            case 7:
	                System.out.println("Exiting...");
	                System.exit(0);
	                
	            default:
	                System.out.println("Invalid Choice");
	            }
	            
	            
	        }
		
			
//			List<Player> playerList = pc.getAllPlayers();
//			playerList.forEach(System.out::println);
//			
//			System.out.println();
//			System.out.println("************View Players List By Team***************\n");
//			List<Player> playerListByTeam = pc.getAllPlayersByTeamName("MI");
//			playerListByTeam.forEach(System.out::println);
//			
//			System.out.println();
//			System.out.println("************View Player Details By ID***************\n");
//			List<Player> playerListById = pc.getPlayersById(45);
//			playerListById.forEach(System.out::println);
//			
			
//			System.out.println();
//			System.out.println("************View Players Details Batsman***************\n");
//			List<Player> playerByCategory = pc.getAllPlayersByCategory("batsman");
//			playerByCategory.forEach(System.out::println);
//			
//			
//			System.out.println();
//			System.out.println("************View Players Details Bowler ***************\n");
//			List<Player> playerByCategoryBowler = pc.getAllPlayersByCategory("bowler");
//			playerByCategoryBowler.forEach(System.out::println);
//			
			
//			System.out.println();
//			System.out.println("************View Player Details By Highest Score***************\n");
//			List<Player> playerByMaxScore = pc.getPlayerMaxScore();
//			playerByMaxScore.forEach(System.out::println);
//			
//			System.out.println();
//			System.out.println("************View Player Details By Highest Wickets***************\n");
//			List<Player> playerByMaxWicket = pc.getPlayerMaxWickets();
//			playerByMaxWicket.forEach(System.out::println);
//			
	}
}
