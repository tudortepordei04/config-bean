package pixel.academy.lazyinit.common;

public class GreekChef implements Chef{

//constructor
public GreekChef() {
    System.out.println("In constructor:" + getClass().getSimpleName());
}

    @Override
    public String getDailyRecipe() {
        return "Greek Salad";
    }
}