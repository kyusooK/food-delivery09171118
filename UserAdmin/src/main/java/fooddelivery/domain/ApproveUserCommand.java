package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class ApproveUserCommand {

    private Long userId;
    private Long adminId;
}
