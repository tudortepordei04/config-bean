package pixel.academy.lazyinit.common;

import org.springframework.context.annotation.Primary;

public class MexicanChef implements Chef {

    public MexicanChef() {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyRecipe() {
        return "Prepara tacos ... !";
    }
}
