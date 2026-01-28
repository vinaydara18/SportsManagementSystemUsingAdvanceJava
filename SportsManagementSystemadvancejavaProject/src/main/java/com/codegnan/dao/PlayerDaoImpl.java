package com.codegnan.dao;

import java.sql.*;
import java.util.*;

import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Player;

public class PlayerDaoImpl implements PlayerDao {

    public List<Player> findAll() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT * FROM players";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Player(
                        rs.getInt("pid"),
                        rs.getString("pname"),
                        rs.getInt("page"),
                        rs.getString("pteam")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Player findById(int pid) {
        Player player = null;
        String sql = "SELECT * FROM players WHERE pid=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                player = new Player(
                        rs.getInt("pid"),
                        rs.getString("pname"),
                        rs.getInt("page"),
                        rs.getString("pteam")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return player;
    }

    public void save(Player p) {
        String sql =
                "INSERT INTO players(pname,page,pteam) VALUES(?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getPname());
            ps.setInt(2, p.getPage());
            ps.setString(3, p.getPteam());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Player p) {
        String sql =
                "UPDATE players SET pname=?, page=?, pteam=? WHERE pid=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getPname());
            ps.setInt(2, p.getPage());
            ps.setString(3, p.getPteam());
            ps.setInt(4, p.getPid());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int pid) {
        String sql = "DELETE FROM players WHERE pid=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pid);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
