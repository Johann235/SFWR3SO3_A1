package SFWR3SO3_A1.Q3;
import java.util.*;
import static org.mockito.Mockito.spy;

interface CatanAgent {
    void init(int playerId);
    Move chooseInitialSettlement(GameState state);
    Move chooseInitialRoad(GameState state);
    Move chooseMove(GameState state);
    Map<ResourceType, Integer> chooseDiscard(GameState state,int discardCount);
    ResourceType chooseResource(GameState state);
    int chooseRobberTarget(GameState state, List<Integer> possibleTargets);
    DevelopmentCard chooseDevelopmentCard(GameState state);
}

class Agent implements CatanAgent{
   int playerId;
   public void init(int playerId){
      this.playerId = playerId;
   }

   public Move chooseInitialSettlement(GameState state){
   }
   public Move chooseInitialRoad(GameState state){

   }
   public Move chooseMove(GameState state){

   }
   public Map<ResourceType, Integer> chooseDiscard(GameState state,int discardCount){

   }
   public ResourceType chooseResource(GameState state){

   }
   public int chooseRobberTarget(GameState state, List<Integer> possibleTargets){

   }
   public DevelopmentCard chooseDevelopmentCard(GameState state){

   }

}

class DevelopmentCard{
}

class Move{
}

class ResourceType{
}

class GameState{
}


public class Game{
   public ArrayList<CatanAgent> agents = new ArrayList<>();
   
}