package daima;

//命令接口
interface OrderCommand{
    void execute();
}
//接收者
class Cooker{
    public void makeFood(){
        System.out.println("厨师制作菜品");
    }
}
//具体命令
class FoodOrder implements OrderCommand{
    private Cooker cooker;
    public FoodOrder(Cooker cooker){
        this.cooker = cooker;
    }
    @Override
    public void execute() {
        cooker.makeFood();
    }
}
//调用者
class Waiter{
    private OrderCommand command;
    public void setCommand(OrderCommand command){
        this.command = command;
    }
    public void submitOrder(){
        command.execute();
    }
}

public class Command {
    public void commandTest(){
        Cooker cook = new Cooker();
        OrderCommand cmd = new FoodOrder(cook);
        Waiter waiter = new Waiter();
        waiter.setCommand(cmd);
        waiter.submitOrder();
    }
}
