package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.OrderDeliveryApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Restaurant_table")
@Data
//<<< DDD / Aggregate Root
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long restaurantId;

    private String name;

    @ElementCollection
    private List<MenuItem> menuList;

    private String businessHours;

    private Boolean isActive;

    private RestaurantStatus status;

    private Date createdAt;

    private Date updatedAt;

    public static RestaurantRepository repository() {
        RestaurantRepository restaurantRepository = OrderDeliveryApplication.applicationContext.getBean(
            RestaurantRepository.class
        );
        return restaurantRepository;
    }

    //<<< Clean Arch / Port Method
    public void changeMenuItemPrice(
        ChangeMenuItemPriceCommand changeMenuItemPriceCommand
    ) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void updateMenuItem(UpdateMenuItemCommand updateMenuItemCommand) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void removeMenuItem(RemoveMenuItemCommand removeMenuItemCommand) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void addMenuItem(AddMenuItemCommand addMenuItemCommand) {
        //implement business logic here:

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
