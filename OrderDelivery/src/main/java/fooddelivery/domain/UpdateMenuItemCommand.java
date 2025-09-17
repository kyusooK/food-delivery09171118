package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class UpdateMenuItemCommand {

    private Long restaurantId;
    private Long menuId;
    private String menuName;
    private Double price;
    private Boolean isAvailable;
}
