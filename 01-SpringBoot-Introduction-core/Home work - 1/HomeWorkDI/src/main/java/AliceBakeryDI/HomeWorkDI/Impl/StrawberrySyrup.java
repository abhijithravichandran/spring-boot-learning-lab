package AliceBakeryDI.HomeWorkDI.Impl;

import AliceBakeryDI.HomeWorkDI.Syrup;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class StrawberrySyrup implements Syrup {

    public void getSyrupType(){
        System.out.println("Strawberry syrup...");
    }
}
