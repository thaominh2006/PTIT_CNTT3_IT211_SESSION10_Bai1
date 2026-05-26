package ra.edu.bai1_session10.service;

import ra.edu.bai1_session10.dto.AddToCartRequest;
import ra.edu.bai1_session10.entity.Cart;

import java.util.List;

public interface CartService {
    Cart addToCart(AddToCartRequest request);
    List<Cart> getCart(String userId);
}
