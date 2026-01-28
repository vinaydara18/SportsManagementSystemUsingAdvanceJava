package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Player;

public interface PlayerDao {

    List<Player> findAll();

    Player findById(int pid);

    void save(Player player);

    void update(Player player);

    void delete(int pid);
}
