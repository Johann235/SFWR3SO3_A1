package SFWR3SO3_A1.Q3;

import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.spy;

public class GameTest {
    @Test
    public void testAgents() {
        int NUM_AGENTS = 4;
        Game Catan = new Game();

        for (int i = 0; i < NUM_AGENTS; i ++ ){
            CatanAgent agent = new Agent();
            CatanAgent agent_spy = spy(agent);
            Catan.agents.add(agent_spy);
        }

        //Run game
        for (int i = 0; i < NUM_AGENTS; i ++ ){
            verify(Catan.agents[i]).ChooseInitialSettlement(); 
            verify(Catan.agents[i]).ChooseInitialRoad(); 
            ///Verify other moves
            
        }
    }
}

