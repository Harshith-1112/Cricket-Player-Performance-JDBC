package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.CricketPlayer;

// DAO interface — defines CRUD operations
// related to CricketPlayer data.

public interface CricketPlayerDao {

    // CREATE — add new player
    void save(CricketPlayer player);

    // READ — fetch all players
    List<CricketPlayer> findAll();

    // READ BY ID — fetch player using ID
    CricketPlayer findById(int id) throws PlayerNotFoundException;

    // UPDATE — modify existing player
    void update(CricketPlayer player) throws PlayerNotFoundException;

    // DELETE — remove player by ID
    void deleteById(int id) throws PlayerNotFoundException;
}
