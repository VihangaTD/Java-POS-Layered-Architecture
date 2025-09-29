/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.layered.dao.custom.impl;

import java.sql.SQLException;
import java.util.List;
import pos.layered.dao.CrudUtil;
import pos.layered.dao.custom.ItemDao;
import pos.layered.entity.ItemEntity;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class ItemDaoImpl implements ItemDao{

    @Override
    public boolean add(ItemEntity t) throws SQLException, ClassNotFoundException {
        return CrudUtil.executeUpdate("INSERT INTO item VALUES (?,?,?,?)", t.getItemId(),t.getItemName(),t.getQoh(),t.getPrice());
    }

    @Override
    public boolean update(ItemEntity t) throws SQLException, ClassNotFoundException {
        return CrudUtil.executeUpdate("UPDATE item SET itemName=?, qoh=?, price= ? WHERE itemId=?",t.getItemName(),t.getQoh(),t.getPrice(), t.getItemId());
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        return CrudUtil.executeUpdate("DELETE FROM item WHERE itemId = ?", id);
    }

    @Override
    public ItemEntity get(Integer id) throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM item WHERE itemId = ?", id);
        while (rst.next()) {
            return new ItemEntity(rst.getInt("itemId"),
                    rst.getString("itemName"),
                    rst.getInt("qoh"),
                    rst.getDouble("price"));
        }
        return null;
    }

    @Override
    public List<ItemEntity> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.executeQuery("SELECT * FROM item");
        List<ItemEntity> itemEntitys = new ArrayList<>();
        while (rst.next()) {
            itemEntitys.add(new ItemEntity(rst.getInt("itemId"),
                    rst.getString("itemName"),
                    rst.getInt("qoh"),
                    rst.getDouble("price")));
        }
        return itemEntitys;
    }
    
}
