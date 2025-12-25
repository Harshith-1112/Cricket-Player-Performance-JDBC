package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.CricketPlayer;



// DAO implementation class — performs CRUD operations
// using JDBC and PreparedStatement.

public class CricketPlayerDaoImpl implements CricketPlayerDao {

    // INSERT record into database
    @Override
    public void save(CricketPlayer player) {

        String sql = "INSERT INTO cricket_player VALUES (?,?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, player.getId());
            pst.setString(2, player.getName());
            pst.setString(3, player.getRole());
            pst.setInt(4, player.getRuns());
            pst.setInt(5, player.getWickets());

            pst.executeUpdate();
            System.out.println("Player inserted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // FETCH all player records
    @Override
    public List<CricketPlayer> findAll() {

        List<CricketPlayer> list = new ArrayList<>();
        String sql = "SELECT * FROM cricket_player";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new CricketPlayer(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getInt(5)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // FETCH player by ID
    @Override
    public CricketPlayer findById(int id) throws PlayerNotFoundException {

        String sql = "SELECT * FROM cricket_player WHERE id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new CricketPlayer(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getInt(5));
            } else {
                throw new PlayerNotFoundException("Player not found: " + id);
            }
        } catch (SQLException e) {
            throw new PlayerNotFoundException(e.getMessage());
        }
    }

    // UPDATE existing record
    @Override
    public void update(CricketPlayer player) throws PlayerNotFoundException {

        String sql = "UPDATE cricket_player SET name=?, role=?, runs=?, wickets=? WHERE id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, player.getName());
            pst.setString(2, player.getRole());
            pst.setInt(3, player.getRuns());
            pst.setInt(4, player.getWickets());
            pst.setInt(5, player.getId());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new PlayerNotFoundException("Update failed");
            }

            System.out.println("Player updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE record by ID
    @Override
    public void deleteById(int id) throws PlayerNotFoundException {

        String sql = "DELETE FROM cricket_player WHERE id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows == 0) {
                throw new PlayerNotFoundException("Delete failed");
            }

            System.out.println("Player deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
