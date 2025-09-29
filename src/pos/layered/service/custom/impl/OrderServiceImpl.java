/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.layered.service.custom.impl;

import pos.layered.dto.OrderDto;
import pos.layered.service.custom.OrderService;
import java.sql.Connection;
import pos.layered.dao.DaoFactory;
import static pos.layered.dao.DaoFactory.DaoTypes.ORDER;
import pos.layered.dao.custom.ItemDao;
import pos.layered.dao.custom.OrderDao;
import pos.layered.dao.custom.OrderDetailDao;
import pos.layered.db.DbConnection;
import pos.layered.dto.OrderDetailsDto;
import pos.layered.entity.ItemEntity;
import pos.layered.entity.OrderDetailEntity;
import pos.layered.entity.OrderEntity;

/**
 *
 * @author ASUS
 */
public class OrderServiceImpl implements OrderService {

    private OrderDao orderDao = (OrderDao) DaoFactory.getDaoFactory().getDao(ORDER);
    private OrderDetailDao orderDetailsDao = (OrderDetailDao) DaoFactory.getDaoFactory().getDao(DaoFactory.DaoTypes.ORDER_DETAIL);
    private ItemDao ItemDao = (ItemDao) DaoFactory.getDaoFactory().getDao(DaoFactory.DaoTypes.ITEM);

    @Override
    public String placeOrder(OrderDto orderDto) throws Exception {
        Connection connection = DbConnection.getInstance().getConnection();
        connection.setAutoCommit(false);

        try {
            if (orderDao.add(new OrderEntity(orderDto.getId(), orderDto.getCustId(), orderDto.getOrderDate(), orderDto.getTotal()))) {
                boolean isOrderDetailsSaved = true;

                for (OrderDetailsDto detailsDto : orderDto.getDetailDtos()) {
                    if (!(orderDetailsDao.add(new OrderDetailEntity(-1, detailsDto.getItemId(), orderDto.getId(), detailsDto.getQty(), detailsDto.getUnitPrice(), detailsDto.getName())))) {
                        isOrderDetailsSaved = false;
                    }
                }

                if (isOrderDetailsSaved) {

                    boolean isItemUpdated = true;

                    for (OrderDetailsDto detailDto : orderDto.getDetailDtos()) {
                        ItemEntity entity = ItemDao.get(detailDto.getItemId());
                        entity.setQoh(entity.getQoh() - detailDto.getQty());
                        if (!(ItemDao.update(entity))) {
                            isItemUpdated = false;
                        }
                    }
                    if (isItemUpdated) {
                        connection.commit();
                        return "Sucess";
                    } else {
                        connection.rollback();
                        return "Item Update Error";
                    }
                } else {
                    connection.rollback();
                    return "Order Details Save Error";
                }

            } else {
                connection.rollback();
                return "Order Saved Error";
            }

        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }
}
