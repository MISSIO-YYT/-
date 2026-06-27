package daima;

interface Study{
    void learn();
}
class RealStudent implements Study{
    @Override
    public void learn() {
        System.out.println("学生认真学习");
    }
}
//代理类
class StudyProxy implements Study{
    private RealStudent student;
    @Override
    public void learn() {
        System.out.println("代理监督学习");
        if(student == null){
            student = new RealStudent();
        }
        student.learn();
    }
}

public class Proxy {
    public void proxyTest(){
        Study study = new StudyProxy();
        study.learn();
    }
}