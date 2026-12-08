package AliceBakeryDI.HomeWorkDI.Impl;


import AliceBakeryDI.HomeWorkDI.Frosting;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ChocolateFrosting implements Frosting {


    public void getFrostingType(){
        System.out.println("Chocolate frosting...");
    }
}
