package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class RestaurantHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<Restaurant>> {

    @Override
    public EntityModel<Restaurant> process(EntityModel<Restaurant> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/changemenuitemprice"
                )
                .withRel("changemenuitemprice")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/updatemenuitem")
                .withRel("updatemenuitem")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/removemenuitem")
                .withRel("removemenuitem")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "addmenuitem")
                .withRel("ddmenuitem")
        );

        return model;
    }
}
