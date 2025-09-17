package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class OrderHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<Order>> {

    @Override
    public EntityModel<Order> process(EntityModel<Order> model) {
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "placeorder")
                .withRel("laceorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "requestdelivery")
                .withRel("equestdelivery")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/pickuporder")
                .withRel("pickuporder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/startdelivery")
                .withRel("startdelivery")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/acceptorderbyrestaurant"
                )
                .withRel("acceptorderbyrestaurant")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/completedelivery"
                )
                .withRel("completedelivery")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/cancelorder")
                .withRel("cancelorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/rejectdelivery")
                .withRel("rejectdelivery")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/acceptdelivery")
                .withRel("acceptdelivery")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/rejectorderbyrestaurant"
                )
                .withRel("rejectorderbyrestaurant")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/prepareorder")
                .withRel("prepareorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "requestpayment")
                .withRel("equestpayment")
        );

        return model;
    }
}
