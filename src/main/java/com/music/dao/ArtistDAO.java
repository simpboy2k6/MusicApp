package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Artist;

public class ArtistDAO {

    public List<Artist> findAll() throws SQLException {
        String sql = "SELECT id, name, country, bio, image FROM artists ORDER BY name";
        List<Artist> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public Artist findById(int id) throws SQLException {
        String sql = "SELECT id, name, country, bio, image FROM artists WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void insert(Artist artist) throws SQLException {
        String sql = "INSERT INTO artists (name, country, bio, image) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountry());
            ps.setString(3, artist.getBio());
            ps.setString(4, artist.getImage());
            ps.executeUpdate();
        }
    }

    public boolean update(Artist artist) throws SQLException {
        String sql = "UPDATE artists SET name = ?, country = ?, bio = ?, image = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountry());
            ps.setString(3, artist.getBio());
            ps.setString(4, artist.getImage());
            ps.setInt(5, artist.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM artists WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Artist map(ResultSet rs) throws SQLException {
        Artist a = new Artist();
        a.setId(rs.getInt("id"));
        a.setName(rs.getString("name"));
        a.setCountry(rs.getString("country"));
        a.setBio(rs.getString("bio"));
        a.setImage(rs.getString("image"));
        return a;
    }
}