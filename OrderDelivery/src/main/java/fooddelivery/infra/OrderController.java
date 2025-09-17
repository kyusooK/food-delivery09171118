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
// @RequestMapping(value="/orders")
@Transactional
public class OrderController {

    @Autowired
    OrderRepository orderRepository;

    @RequestMapping(
        value = "/ordersplaceorder",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public Order placeOrder(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody PlaceOrderCommand placeOrderCommand
    ) throws Exception {
        System.out.println("##### /order/placeOrder  called #####");
        Order order = new Order();
        order.placeOrder(placeOrderCommand);
        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/ordersrequestdelivery",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public Order requestDelivery(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody RequestDeliveryCommand requestDeliveryCommand
    ) throws Exception {
        System.out.println("##### /order/requestDelivery  called #####");
        Order order = new Order();
        order.requestDelivery(requestDeliveryCommand);
        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/pickuporder",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order pickupOrder(
        @PathVariable(value = "id") Long id,
        @RequestBody PickupOrderCommand pickupOrderCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/pickupOrder  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.pickupOrder(pickupOrderCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/startdelivery",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order startDelivery(
        @PathVariable(value = "id") Long id,
        @RequestBody StartDeliveryCommand startDeliveryCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/startDelivery  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.startDelivery(startDeliveryCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/acceptorderbyrestaurant",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order acceptOrderByRestaurant(
        @PathVariable(value = "id") Long id,
        @RequestBody AcceptOrderByRestaurantCommand acceptOrderByRestaurantCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /order/acceptOrderByRestaurant  called #####"
        );
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.acceptOrderByRestaurant(acceptOrderByRestaurantCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/completedelivery",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order completeDelivery(
        @PathVariable(value = "id") Long id,
        @RequestBody CompleteDeliveryCommand completeDeliveryCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/completeDelivery  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.completeDelivery(completeDeliveryCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/cancelorder",
        method = RequestMethod.DELETE,
        produces = "application/json;charset=UTF-8"
    )
    public Order cancelOrder(
        @PathVariable(value = "id") Long id,
        @RequestBody CancelOrderCommand cancelOrderCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/cancelOrder  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.cancelOrder(cancelOrderCommand);

        orderRepository.delete(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/rejectdelivery",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order rejectDelivery(
        @PathVariable(value = "id") Long id,
        @RequestBody RejectDeliveryCommand rejectDeliveryCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/rejectDelivery  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.rejectDelivery(rejectDeliveryCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/acceptdelivery",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order acceptDelivery(
        @PathVariable(value = "id") Long id,
        @RequestBody AcceptDeliveryCommand acceptDeliveryCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/acceptDelivery  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.acceptDelivery(acceptDeliveryCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/rejectorderbyrestaurant",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order rejectOrderByRestaurant(
        @PathVariable(value = "id") Long id,
        @RequestBody RejectOrderByRestaurantCommand rejectOrderByRestaurantCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /order/rejectOrderByRestaurant  called #####"
        );
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.rejectOrderByRestaurant(rejectOrderByRestaurantCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/orders/{id}/prepareorder",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public Order prepareOrder(
        @PathVariable(value = "id") Long id,
        @RequestBody PrepareOrderCommand prepareOrderCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /order/prepareOrder  called #####");
        Optional<Order> optionalOrder = orderRepository.findById(id);

        optionalOrder.orElseThrow(() -> new Exception("No Entity Found"));
        Order order = optionalOrder.get();
        order.prepareOrder(prepareOrderCommand);

        orderRepository.save(order);
        return order;
    }

    @RequestMapping(
        value = "/ordersrequestpayment",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public Order requestPayment(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody RequestPaymentCommand requestPaymentCommand
    ) throws Exception {
        System.out.println("##### /order/requestPayment  called #####");
        Order order = new Order();
        order.requestPayment(requestPaymentCommand);
        orderRepository.save(order);
        return order;
    }
}
//>>> Clean Arch / Inbound Adaptor
