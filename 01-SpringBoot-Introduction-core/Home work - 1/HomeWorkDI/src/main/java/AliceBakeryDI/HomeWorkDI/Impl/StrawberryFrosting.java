package AliceBakeryDI.HomeWorkDI.Impl;

import AliceBakeryDI.HomeWorkDI.Frosting;
import org.springframework.stereotype.Component;


@Component
public class StrawberryFrosting implements Frosting {

    public void getFrostingType(){
        System.out.println("Strawberry frosting...");
    }
}
