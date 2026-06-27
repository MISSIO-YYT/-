package daima;

public class Singleton {
    //私有构造
    private Singleton(){}
    //唯一实例
    private static final Singleton instance = new Singleton();
    //获取实例方法
    public static Singleton getInstance(){
        return instance;
    }
    //业务方法
    public void singletonWork(){
        System.out.println("单例模式执行任务");
    }
    //测试方法
    public void singleTest(){
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println(s1==s2);
    }
}