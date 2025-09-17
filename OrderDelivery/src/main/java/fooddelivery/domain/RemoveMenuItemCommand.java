package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class RemoveMenuItemCommand {

    private Long restaurantId;
    private Long menuId;
}
