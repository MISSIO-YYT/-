package daima;

import java.util.HashMap;
import java.util.Map;

interface Game{
    void startGame();
}
class Chess implements Game{
    @Override
    public void startGame() {
        System.out.println("开始下棋");
    }
}
//享元工厂
class GameFactory{
    private static Map<String,Game> pool = new HashMap<>();
    public static Game getGame(String type){
        if(!pool.containsKey(type)){
            pool.put(type,new Chess());
        }
        return pool.get(type);
    }
}

public class Flyweight {
    public void flyTest(){
        Game g1 = GameFactory.getGame("chess");
        Game g2 = GameFactory.getGame("chess");
        g1.startGame();
        System.out.println(g1==g2);
    }
}
