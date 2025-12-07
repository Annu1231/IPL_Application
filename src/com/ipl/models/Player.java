/**
 * 
 */
package com.ipl.models;

/**
 Anoop 
 04-Dec-2025 
 11:05:51 am 

 */
public class Player {

	private int jerseyNo;
	private String name;
	private String category;
	private int runs;
	private String iplTeam;
	private double strikeRate;
	private int wickets;
	private String country;
	
	
	
	public int getJerseyNo() {
		return jerseyNo;
	}

	public void setJerseyNo(int jerseyNo) {
		this.jerseyNo = jerseyNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public int getRuns() {
		return runs;
	}

	public void setRuns(int runs) {
		this.runs = runs;
	}

	public String getIplTeam() {
		return iplTeam;
	}

	public void setIplTeam(String iplTeam) {
		this.iplTeam = iplTeam;
	}

	public double getStrikeRate() {
		return strikeRate;
	}

	public void setStrikeRate(double strikeRate) {
		this.strikeRate = strikeRate;
	}

	public int getWickets() {
		return wickets;
	}

	public void setWickets(int wickets) {
		this.wickets = wickets;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}


	public Player(int jerseyNo, String name, int runs, String iplTeam) {
		super();
		this.jerseyNo = jerseyNo;
		this.name = name;
		this.runs = runs;
		this.iplTeam = iplTeam;
	}

	public Player() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	public Player(int jerseyNo, String name, String category, int runs, String iplTeam, double strikeRate, int wickets,
			String country) {
		super();
		this.jerseyNo = jerseyNo;
		this.name = name;
		this.category = category;
		this.runs = runs;
		this.iplTeam = iplTeam;
		this.strikeRate = strikeRate;
		this.wickets = wickets;
		this.country = country;
	}

	@Override
	public String toString() {
		return "Player [jerseyNo=" + jerseyNo + ", name=" + name + ", category=" + category + ", runs=" + runs
				+ ", iplTeam=" + iplTeam + ", strikeRate=" + strikeRate + ", wickets=" + wickets + ", country="
				+ country + "]";
	}
	
	
	
}
