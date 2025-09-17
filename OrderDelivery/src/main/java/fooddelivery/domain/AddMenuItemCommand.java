package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class AddMenuItemCommand {

    private Long restaurantId;
    private String menuName;
    private Double price;
    private Boolean isAvailable;
}
