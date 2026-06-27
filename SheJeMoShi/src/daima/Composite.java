package daima;

import java.util.ArrayList;
import java.util.List;

abstract class FileNode{
    public abstract void printName();
}
//叶子节点
class TextFile extends FileNode{
    private String fileName;
    public TextFile(String name){
        this.fileName = name;
    }
    @Override
    public void printName() {
        System.out.println("文件："+fileName);
    }
}
//容器节点
class Folder extends FileNode{
    private List<FileNode> nodeList = new ArrayList<>();
    public void addNode(FileNode node){
        nodeList.add(node);
    }
    @Override
    public void printName() {
        for(FileNode n : nodeList){
            n.printName();
        }
    }
}

public class Composite {
    public void compositeTest(){
        Folder folder = new Folder();
        folder.addNode(new TextFile("作业.txt"));
        folder.printName();
    }
}
