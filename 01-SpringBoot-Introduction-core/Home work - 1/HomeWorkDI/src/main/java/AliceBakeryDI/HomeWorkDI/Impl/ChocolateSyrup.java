package AliceBakeryDI.HomeWorkDI.Impl;


import AliceBakeryDI.HomeWorkDI.Syrup;
import org.springframework.stereotype.Component;

@Component
public class ChocolateSyrup implements Syrup {

    @Override
    public void getSyrupType(){
        System.out.println("Chocolate syrup...");
    }
}
