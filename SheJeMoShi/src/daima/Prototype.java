package daima;

class Student implements Cloneable{
    private String stuName;
    public void setName(String name){
        this.stuName = name;
    }
    public String getName(){
        return stuName;
    }
    //克隆方法
    @Override
    public Student clone() throws CloneNotSupportedException {
        return (Student)super.clone();
    }
}

public class Prototype {
    //作业调用方法
    public void protoTest() throws CloneNotSupportedException {
        Student s1 = new Student();
        s1.setName("软工学生");
        Student s2 = s1.clone();
        System.out.println("原对象："+s1.getName());
        System.out.println("克隆对象："+s2.getName());
    }
}
