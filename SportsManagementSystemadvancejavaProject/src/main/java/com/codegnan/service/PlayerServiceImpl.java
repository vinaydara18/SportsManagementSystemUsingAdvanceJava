package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.PlayerDao;
import com.codegnan.dao.PlayerDaoImpl;
import com.codegnan.model.Player;

public class PlayerServiceImpl implements PlayerService {

    private PlayerDao dao = new PlayerDaoImpl();

    public List<Player> getAllPlayers() {
        return dao.findAll();
    }

    public Player getPlayer(int pid) {
        return dao.findById(pid);
    }

    public void addPlayer(Player player) {
        dao.save(player);
    }

    public void updatePlayer(Player player) {
        dao.update(player);
    }

    public void deletePlayer(int pid) {
        dao.delete(pid);
    }
}
