package com.isl.db;

import com.isl.model.Sign;
import com.isl.model.SearchResult;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SignDAO {

    public List<Sign> searchSigns(String keyword) {
        List<Sign> results = new ArrayList<>();
        String sql = "SELECT s.sign_id, s.sign_word, s.description, " +
                     "c.category_id, c.category_name, " +
                     "gm.media_path, gm.media_type " +
                     "FROM sign s " +
                     "JOIN category c ON s.category_id = c.category_id " +
                     "LEFT JOIN gesture_media gm ON s.sign_id = gm.sign_id " +
                     "WHERE s.sign_word LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) results.add(mapSign(rs));
            System.out.println("searchSigns result: " + results.size() + " rows");
        } catch (SQLException e) {
            System.err.println("Search error: " + e.getMessage());
            e.printStackTrace();
        }
        return results;
    }

    public List<Sign> getAllSigns() {
        List<Sign> results = new ArrayList<>();
        String sql = "SELECT s.sign_id, s.sign_word, s.description, " +
                     "c.category_id, c.category_name, " +
                     "gm.media_path, gm.media_type " +
                     "FROM sign s " +
                     "JOIN category c ON s.category_id = c.category_id " +
                     "LEFT JOIN gesture_media gm ON s.sign_id = gm.sign_id";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) results.add(mapSign(rs));
            System.out.println("getAllSigns result: " + results.size() + " rows");
        } catch (SQLException e) {
            System.err.println("GetAll error: " + e.getMessage());
            e.printStackTrace();
        }
        return results;
    }

    public List<Sign> getSignsByCategory(String categoryName) {
        List<Sign> results = new ArrayList<>();
        String sql = "SELECT s.sign_id, s.sign_word, s.description, " +
                     "c.category_id, c.category_name, " +
                     "gm.media_path, gm.media_type " +
                     "FROM sign s " +
                     "JOIN category c ON s.category_id = c.category_id " +
                     "LEFT JOIN gesture_media gm ON s.sign_id = gm.sign_id " +
                     "WHERE c.category_name = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, categoryName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) results.add(mapSign(rs));
        } catch (SQLException e) {
            System.err.println("Filter error: " + e.getMessage());
            e.printStackTrace();
        }
        return results;
    }

    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        categories.add("All");
        String sql = "SELECT category_name FROM category ORDER BY category_name";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) categories.add(rs.getString("category_name"));
            System.out.println("getAllCategories result: " + categories.size() + " items");
        } catch (SQLException e) {
            System.err.println("Category error: " + e.getMessage());
            e.printStackTrace();
        }
        return categories;
    }

    public void saveSearchHistory(int userId, String searchWord) {
        String sql = "INSERT INTO search_history (user_id, search_word, search_time) VALUES (?, ?, NOW())";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, searchWord);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("History error: " + e.getMessage());
        }
    }

    public List<SearchResult> getTopSearches() {
        List<SearchResult> results = new ArrayList<>();
        String sql = "SELECT search_word, COUNT(*) AS cnt " +
                     "FROM search_history " +
                     "GROUP BY search_word " +
                     "ORDER BY cnt DESC LIMIT 10";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next())
                results.add(new SearchResult(rs.getString("search_word"), rs.getInt("cnt")));
        } catch (SQLException e) {
            System.err.println("Analytics error: " + e.getMessage());
        }
        return results;
    }

    public List<SearchResult> getSignsPerCategory() {
        List<SearchResult> results = new ArrayList<>();
        String sql = "SELECT c.category_name, COUNT(s.sign_id) AS cnt " +
                     "FROM category c " +
                     "LEFT JOIN sign s ON c.category_id = s.category_id " +
                     "GROUP BY c.category_name ORDER BY cnt DESC";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next())
                results.add(new SearchResult(rs.getString("category_name"), rs.getInt("cnt")));
        } catch (SQLException e) {
            System.err.println("Category count error: " + e.getMessage());
        }
        return results;
    }

    public int validateUser(String username, String email) {
        String sql = "SELECT user_id FROM user WHERE user_name = ? AND email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("user_id");
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    private Sign mapSign(ResultSet rs) throws SQLException {
        return new Sign(
                rs.getInt("sign_id"),
                rs.getString("sign_word"),
                rs.getString("description"),
                rs.getInt("category_id"),
                rs.getString("category_name"),
                rs.getString("media_path"),
                rs.getString("media_type")
        );
    }
}
