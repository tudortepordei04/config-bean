package pixel.academy.lazyinit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pixel.academy.lazyinit.common.*;

@Configuration
public class RestaurantConfig {

    @Bean("greekchef")
    public Chef greekChef() {
        return new GreekChef();
    }

    @Bean("italiakchef")
    public Chef ItalianChef() {
        return new ItalianChef();
    }

    @Bean("frenchchef")
    public Chef FrenchChef() {
        return new FrenchChef();
    }

    @Bean("turkishchef")
    public Chef TurkishChef() {
        return new TurkishChef();
    }

    @Bean("mexicachef")
    public Chef MexicanChef() {
        return new MexicanChef();
    }
}
