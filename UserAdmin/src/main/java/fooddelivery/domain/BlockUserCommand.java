package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class BlockUserCommand {

    private Long userId;
    private Long adminId;
    private String reason;
}
