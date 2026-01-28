package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Player;

public interface PlayerService {

    List<Player> getAllPlayers();

    Player getPlayer(int pid);

    void addPlayer(Player player);

    void updatePlayer(Player player);

    void deletePlayer(int pid);
}
