package daima;

//实现接口
interface Color{
    void getColor();
}
class Blue implements Color{
    @Override
    public void getColor() {
        System.out.println("蓝色");
    }
}
//抽象抽象
abstract class Goods{
    protected Color color;
    public Goods(Color color){
        this.color = color;
    }
    public abstract void show();
}
//具体实体
class Bag extends Goods{
    public Bag(Color color) {
        super(color);
    }
    @Override
    public void show() {
        System.out.print("背包颜色：");
        color.getColor();
    }
}

public class Bridge {
    public void bridgeTest(){
        Goods bag = new Bag(new Blue());
        bag.show();
    }
}
