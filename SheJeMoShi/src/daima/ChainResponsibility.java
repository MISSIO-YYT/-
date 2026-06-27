package daima;

abstract class ApprovalHandler{
    protected ApprovalHandler nextHandler;
    public void setNext(ApprovalHandler next){
        this.nextHandler = next;
    }
    public abstract void approve(int money);
}
class TeacherHandler extends ApprovalHandler{
    @Override
    public void approve(int money) {
        if(money <= 500){
            System.out.println("辅导员审批通过");
        }else if(nextHandler != null){
            nextHandler.approve(money);
        }
    }
}
class SchoolHandler extends ApprovalHandler{
    @Override
    public void approve(int money) {
        System.out.println("学校领导审批通过");
    }
}

public class ChainResponsibility {
    public void chainTest(){
        ApprovalHandler t = new TeacherHandler();
        ApprovalHandler s = new SchoolHandler();
        t.setNext(s);
        t.approve(1000);
    }
}
