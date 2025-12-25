package com.codegnan.service;


import java.util.List;

import com.codegnan.dao.CricketPlayerDao;
import com.codegnan.dao.CricketPlayerDaoImpl;
import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.CricketPlayer;

// Service implementation — acts as middle layer
// between Controller and DAO

public class CricketPlayerServiceImpl implements CricketPlayerService {

    private CricketPlayerDao dao = new CricketPlayerDaoImpl();

    @Override
    public void addPlayer(CricketPlayer player) {
        dao.save(player);
    }

    @Override
    public List<CricketPlayer> getAllPlayers() {
        return dao.findAll();
    }

    @Override
    public CricketPlayer getPlayerById(int id) throws PlayerNotFoundException {
        return dao.findById(id);
    }

    @Override
    public void updatePlayer(CricketPlayer player) throws PlayerNotFoundException {
        dao.update(player);
    }

    @Override
    public void deletePlayer(int id) throws PlayerNotFoundException {
        dao.deleteById(id);
    }
}

