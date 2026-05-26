package ra.edu.bai1_session10.repository;

import org.springframework.stereotype.Repository;
import ra.edu.bai1_session10.entity.Cart;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CartRepository {
    private final Map<Long, Cart> storage = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Cart save(Cart cart) {
        if (cart.getId() == null) {
            cart.setId(idGenerator.getAndIncrement());
        }
        storage.put(cart.getId(), cart);
        return cart;
    }

    public Optional<Cart> findByUserIdAndProductId(String userId, String productId) {
        return storage.values().stream()
                .filter(cart -> cart.getUserId().equals(userId) && cart.getProductId().equals(productId))
                .findFirst();
    }

    public List<Cart> findByUserId(String userId) {
        return storage.values().stream()
                .filter(cart -> cart.getUserId().equals(userId))
                .toList();
    }

    public void delete(Cart cart) {
        storage.remove(cart.getId());
    }
}
