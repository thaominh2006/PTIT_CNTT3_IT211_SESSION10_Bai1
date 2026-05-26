package ra.edu.bai1_session10.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.bai1_session10.dto.AddToCartRequest;
import ra.edu.bai1_session10.entity.Cart;
import ra.edu.bai1_session10.repository.CartRepository;
import ra.edu.bai1_session10.service.CartService;

import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;

    @Override
    public Cart addToCart(AddToCartRequest request) {
        log.info("Adding to cart - userId: {}, productId: {}, quantity: {}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        var existingItemOpt = cartRepository.findByUserIdAndProductId(
                request.getUserId(), request.getProductId()
        );

        if (existingItemOpt.isPresent()) {
            Cart existingItem = existingItemOpt.get();
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            existingItem.setQuantity(newQuantity);
            cartRepository.save(existingItem);
            log.info("Updated existing cart item - id: {}, new quantity: {}", existingItem.getId(), newQuantity);
            return existingItem;
        } else {
            Cart newItem = new Cart();
            newItem.setUserId(request.getUserId());
            newItem.setProductId(request.getProductId());
            newItem.setQuantity(request.getQuantity());
            Cart saved = cartRepository.save(newItem);
            log.info("Created new cart item - id: {}, quantity: {}", saved.getId(), saved.getQuantity());
            return saved;
        }
    }

    @Override
    public List<Cart> getCart(String userId) {
        log.info("Fetching cart for userId: {}", userId);
        return cartRepository.findByUserId(userId);
    }
}
