package ra.edu.bai1_session10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ra.edu.bai1_session10.dto.AddToCartRequest;
import ra.edu.bai1_session10.entity.Cart;
import ra.edu.bai1_session10.service.CartService;

import java.util.List;
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<Cart> addToCart(@Valid @RequestBody AddToCartRequest request) {
        log.debug("Received POST /add with body: userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());
        Cart result = cartService.addToCart(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Cart>> getCart(@PathVariable String userId) {
        log.debug("Received GET /cart/{}", userId);
        if (userId == null || userId.isBlank()) {
            log.warn("User ID is blank in GET request");
            return ResponseEntity.badRequest().build();
        }
        List<Cart> items = cartService.getCart(userId);
        return ResponseEntity.ok(items);
    }
}
