package daima;

interface Food{
    void eat();
}
class Noodles implements Food{
    @Override
    public void eat() {
        System.out.println("吃面条");
    }
}
//抽象装饰
abstract class FoodDecorator implements Food{
    protected Food food;
    public FoodDecorator(Food food){
        this.food = food;
    }
}
//具体装饰
class EggDecorator extends FoodDecorator{
    public EggDecorator(Food food) {
        super(food);
    }
    @Override
    public void eat() {
        food.eat();
        System.out.println("加鸡蛋");
    }
}

public class Decorator {
    public void decoratorTest(){
        Food food = new EggDecorator(new Noodles());
        food.eat();
    }
}
