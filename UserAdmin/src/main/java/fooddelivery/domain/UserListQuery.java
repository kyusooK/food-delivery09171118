package fooddelivery.domain;

import java.util.Date;
import lombok.Data;

@Data
public class UserListQuery {

    private UserType userType;
    private UserAdminStatus adminStatus;
    private Integer page;
    private Integer size;
}
