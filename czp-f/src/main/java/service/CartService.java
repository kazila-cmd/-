package service;

import java.sql.SQLException;

import dao.CartDao;
import model.Cart;


public class CartService {
    private CartDao cartDao = new CartDao();

    public Cart getCartById(int cartId) {
        try {
            return cartDao.getCartItemById(cartId);
        } catch (SQLException e) {
            // Handle exception appropriately, e.g., log error or throw custom exception
            e.printStackTrace();
            // You may want to throw a custom exception or return an appropriate error response
            throw new RuntimeException("Error retrieving cart item", e);
        }
    }
}
