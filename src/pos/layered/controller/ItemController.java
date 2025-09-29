/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.layered.controller;

import java.util.List;
import pos.layered.dto.ItemDto;
import pos.layered.service.ServiceFactory;
import pos.layered.service.custom.ItemService;

/**
 *
 * @author ASUS
 */
public class ItemController {
    
    ItemService itemService = (ItemService) ServiceFactory.getServiceFactory().getService(ServiceFactory.ServiceType.ITEM);

    public String addItem(ItemDto item) throws Exception {
        return itemService.addItem(item);
    }
    
    public String updateItem(ItemDto item) throws Exception {
        return itemService.updateItem(item);
    }
    public String deleteItem(Integer id) throws Exception {
        return itemService.deleteItem(id);
    }
    public ItemDto getItem(Integer id) throws Exception {
        return itemService.getItem(id);
    }
    
    public List<ItemDto> getAllItems() throws Exception {
        return itemService.getAllItems();
    }
    
}
