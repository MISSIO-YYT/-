package daima;

//目标接口
interface PhoneCharge{
    void charge();
}
//被适配类
class OldCharger{
    public void oldCharge(){
        System.out.println("老式充电器供电");
    }
}
//适配器
class ChargeAdapter extends OldCharger implements PhoneCharge{
    @Override
    public void charge() {
        oldCharge();
    }
}

public class Adapter {
    public void adapterTest(){
        PhoneCharge charge = new ChargeAdapter();
        charge.charge();
    }
}
