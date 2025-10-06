import java.util.*; //just import this in case


//use extends to make this a subclass or child class of Thing
public class TypeA extends Thing {
    public TypeA(int row, int col, char lab){
        super(row, col, 'r');
    }

    //java keeps complaining to me that this must be added lol
    public void maybeTurn(Random rand) {
        int i = rand.nextInt(3);
        //use the code inside DotChaser
        if (i == 1){
            rightTurn();
        }else if (i == 2){
            leftTurn();
        }
        step();
    }
}