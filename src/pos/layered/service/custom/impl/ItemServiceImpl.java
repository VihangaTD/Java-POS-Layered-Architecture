/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.layered.service.custom.impl;

import java.util.ArrayList;
import java.util.List;
import pos.layered.dao.DaoFactory;
import pos.layered.dao.custom.ItemDao;
import pos.layered.dto.ItemDto;
import pos.layered.entity.ItemEntity;
import pos.layered.service.custom.ItemService;

/**
 *
 * @author ASUS
 */
public class ItemServiceImpl implements ItemService{
    
    private ItemDao itemDao = (ItemDao) DaoFactory.getDaoFactory().getDao(DaoFactory.DaoTypes.ITEM);

    @Override
    public String addItem(ItemDto itemDto) throws Exception {
        if(itemDao.add(new ItemEntity(itemDto.getItemId(), itemDto.getItemName(),itemDto.getQoh(), itemDto.getPrice()))){
            return "Successfully Added";
        }else{
            return "Fail";
        }
    }

    @Override
    public String updateItem(ItemDto itemDto) throws Exception {
        if(itemDao.update(new ItemEntity(itemDto.getItemId(), itemDto.getItemName(),itemDto.getQoh(), itemDto.getPrice()))){
            return "Successfully Updated";
        }else{
            return "Fail";
        }
    }

    @Override
    public String deleteItem(Integer id) throws Exception {
        if(itemDao.delete(id)){
            return "Successfully Deleted";
        }else{
            return "Fail";
        }
    }

    @Override
    public ItemDto getItem(Integer id) throws Exception {
        ItemEntity entity = itemDao.get(id);
        return new ItemDto(entity.getItemId(), entity.getItemName(), entity.getQoh(), entity.getPrice());
    }

    @Override
    public List<ItemDto> getAllItems() throws Exception {
        List<ItemDto> dtos = new ArrayList<>();
        List<ItemEntity> entitys = itemDao.getAll();
        
        for (ItemEntity entity : entitys) {
            dtos.add(new ItemDto(entity.getItemId(), entity.getItemName(), entity.getQoh(), entity.getPrice()));
        }
        return dtos;
    }
    
}
