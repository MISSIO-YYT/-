package daima;

class AirCon{
    public void open(){
        System.out.println("打开空调");
    }
}
class Curtain{
    public void close(){
        System.out.println("拉上窗帘");
    }
}
//外观统一调用
class HomeView{
    private AirCon air = new AirCon();
    private Curtain cur = new Curtain();
    public void restMode(){
        air.open();
        cur.close();
    }
}

public class Facade {
    public void facadeTest(){
        HomeView home = new HomeView();
        home.restMode();
    }
}
