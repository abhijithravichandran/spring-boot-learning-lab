package AliceBakeryDI.HomeWorkDI;

import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    Syrup syrup;
    Frosting frosting;

    CakeBaker(Syrup syrup, Frosting frosting) {
        this.syrup = syrup;
        this.frosting = frosting;
    }

    public void bakeCake(){
        frosting.getFrostingType();
        syrup.getSyrupType();
    }
}
