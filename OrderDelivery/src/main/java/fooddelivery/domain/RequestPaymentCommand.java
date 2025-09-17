package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class RequestPaymentCommand {

    private Long orderId;
    private String paymentMethod;
}
