package ra.edu.bai1_session10.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddToCartRequest {
    @NotBlank(message = "userId cannot be blank")
    private String userId;

    @NotBlank(message = "productId cannot be blank")
    private String productId;

    @NotNull(message = "quantity is required")
    @Min(value = 1, message = "quantity must be > 0")
    private Integer quantity;
}
