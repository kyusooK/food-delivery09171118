package fooddelivery.infra;

import fooddelivery.domain.*;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//<<< Clean Arch / Inbound Adaptor

@RestController
// @RequestMapping(value="/restaurants")
@Transactional
public class RestaurantController {

    @Autowired
    RestaurantRepository restaurantRepository;

    @RequestMapping(
        value = "/restaurants/{id}/changemenuitemprice",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Restaurant changeMenuItemPrice(
        @PathVariable(value = "id") Long id,
        @RequestBody ChangeMenuItemPriceCommand changeMenuItemPriceCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /restaurant/changeMenuItemPrice  called #####"
        );
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(
            id
        );

        optionalRestaurant.orElseThrow(() -> new Exception("No Entity Found"));
        Restaurant restaurant = optionalRestaurant.get();
        restaurant.changeMenuItemPrice(changeMenuItemPriceCommand);

        restaurantRepository.save(restaurant);
        return restaurant;
    }

    @RequestMapping(
        value = "/restaurants/{id}/updatemenuitem",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Restaurant updateMenuItem(
        @PathVariable(value = "id") Long id,
        @RequestBody UpdateMenuItemCommand updateMenuItemCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /restaurant/updateMenuItem  called #####");
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(
            id
        );

        optionalRestaurant.orElseThrow(() -> new Exception("No Entity Found"));
        Restaurant restaurant = optionalRestaurant.get();
        restaurant.updateMenuItem(updateMenuItemCommand);

        restaurantRepository.save(restaurant);
        return restaurant;
    }

    @RequestMapping(
        value = "/restaurants/{id}/removemenuitem",
        method = RequestMethod.DELETE,
        produces = "application/json;charset=UTF-8"
    )
    public Restaurant removeMenuItem(
        @PathVariable(value = "id") Long id,
        @RequestBody RemoveMenuItemCommand removeMenuItemCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /restaurant/removeMenuItem  called #####");
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(
            id
        );

        optionalRestaurant.orElseThrow(() -> new Exception("No Entity Found"));
        Restaurant restaurant = optionalRestaurant.get();
        restaurant.removeMenuItem(removeMenuItemCommand);

        restaurantRepository.delete(restaurant);
        return restaurant;
    }

    @RequestMapping(
        value = "/restaurantsaddmenuitem",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public Restaurant addMenuItem(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody AddMenuItemCommand addMenuItemCommand
    ) throws Exception {
        System.out.println("##### /restaurant/addMenuItem  called #####");
        Restaurant restaurant = new Restaurant();
        restaurant.addMenuItem(addMenuItemCommand);
        restaurantRepository.save(restaurant);
        return restaurant;
    }
}
//>>> Clean Arch / Inbound Adaptor
