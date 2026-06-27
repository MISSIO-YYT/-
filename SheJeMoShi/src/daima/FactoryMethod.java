package daima;

public class FactoryMethod {
    //产品抽象
    interface Fruit{
        void show();
    }
    //具体产品
    class Apple implements Fruit{
        @Override
        public void show() {
            System.out.println("生产苹果");
        }
    }
    class Banana implements Fruit{
        @Override
        public void show() {
            System.out.println("生产香蕉");
        }
    }
    //工厂抽象
    interface FruitFactory{
        Fruit createFruit();
    }
    //具体工厂
    class AppleFactory implements FruitFactory{
        @Override
        public Fruit createFruit() {
            return new Apple();
        }
    }

    //作业要求核心调用方法
    public void factoryTest(){
        FruitFactory factory = new AppleFactory();
        Fruit fruit = factory.createFruit();
        fruit.show();
    }
}
