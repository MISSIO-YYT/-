package daima;

public class Builder {
    private String name;
    private int age;

    private Builder(BuilderBuild build){
        this.name = build.name;
        this.age = build.age;
    }

    public static class BuilderBuild{
        private String name;
        private int age;

        public BuilderBuild setName(String name){
            this.name = name;
            return this;
        }
        public BuilderBuild setAge(int age){
            this.age = age;
            return this;
        }
        public Builder build(){
            return new Builder(this);
        }
    }

    public void showInfo(){
        System.out.println("姓名："+name+" 年龄："+age);
    }

    //核心测试方法
    public void builderTest(){
        Builder person = new BuilderBuild().setName("学生").setAge(20).build();
        person.showInfo();
    }
}

