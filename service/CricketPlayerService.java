package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.CricketPlayer;

// Service interface — contains business logic methods

public interface CricketPlayerService {

    void addPlayer(CricketPlayer player);

    List<CricketPlayer> getAllPlayers();

    CricketPlayer getPlayerById(int id) throws PlayerNotFoundException;

    void updatePlayer(CricketPlayer player) throws PlayerNotFoundException;

    void deletePlayer(int id) throws PlayerNotFoundException;
}
