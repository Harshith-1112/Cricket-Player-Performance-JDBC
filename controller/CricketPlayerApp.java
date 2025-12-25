package com.codegnan.controller;

import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.CricketPlayer;
import com.codegnan.service.CricketPlayerService;
import com.codegnan.service.CricketPlayerServiceImpl;

// Controller class — contains the main method and performs CRUD
// operations by communicating with the Service layer.

public class CricketPlayerApp {

    public static void main(String[] args) {

        // Creating Service object to access CRUD operations
        CricketPlayerService service = new CricketPlayerServiceImpl();

        // CREATE — inserting player records
        service.addPlayer(new CricketPlayer(1, "Virat Kohli", "Batsman", 13000, 4));
        service.addPlayer(new CricketPlayer(2, "Rohit Sharma", "Batsman", 11000, 2));
        service.addPlayer(new CricketPlayer(3, "Jasprit Bumrah", "Bowler", 300, 350));

        System.out.println("Players inserted successfully");

        // READ — fetch all players
        System.out.println("\nAll Players:");
        List<CricketPlayer> players = service.getAllPlayers();
        for (CricketPlayer p : players) {
            System.out.println(p);
        }

        // READ BY ID
        try {
            System.out.println("\nFetching player with ID 1");
            CricketPlayer player = service.getPlayerById(1);
            System.out.println(player);
        } catch (PlayerNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // UPDATE
        try {
            System.out.println("\nUpdating player with ID 3");
            service.updatePlayer(new CricketPlayer(3, "Jasprit Bumrah", "Bowler", 350, 380));
        } catch (PlayerNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // DELETE
        try {
            System.out.println("\nDeleting player with ID 2");
            service.deletePlayer(2);
        } catch (PlayerNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
