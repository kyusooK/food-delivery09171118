package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.UserAdminApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "User_table")
@Data
//<<< DDD / Aggregate Root
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    private UserType userType;

    private PersonalInfo personalInfo;

    private UserAdminStatus adminStatus;

    private String role;

    private Date createdAt;

    private Date updatedAt;

    private Date deletedAt;

    private Long adminId;

    private Date statusChangedAt;

    private Date changedByAdminAt;

    private DeliveryRider deliveryRider;

    private String status;

    public static UserRepository repository() {
        UserRepository userRepository = UserAdminApplication.applicationContext.getBean(
            UserRepository.class
        );
        return userRepository;
    }

    //<<< Clean Arch / Port Method
    public void approveUser(ApproveUserCommand approveUserCommand) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void blockUser(BlockUserCommand blockUserCommand) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void deleteUser(DeleteUserCommand deleteUserCommand) {
        //implement business logic here:

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
