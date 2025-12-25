package com.codegnan.model;

//Model class — represents cricket_player table

public class CricketPlayer {

 private int id;
 private String name;
 private String role;
 private int runs;
 private int wickets;

 public CricketPlayer(int id, String name, String role, int runs, int wickets) {
     this.id = id;
     this.name = name;
     this.role = role;
     this.runs = runs;
     this.wickets = wickets;
 }

 public int getId() { return id; }
 public String getName() { return name; }
 public String getRole() { return role; }
 public int getRuns() { return runs; }
 public int getWickets() { return wickets; }

 @Override
 public String toString() {
     return "CricketPlayer [id=" + id + ", name=" + name +
            ", role=" + role + ", runs=" + runs +
            ", wickets=" + wickets + "]";
 }
}
