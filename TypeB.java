import java.util.*;//import this just in case, may or may not be used

//same thing as with TypeA, we can super into Thing using the number of parameters as identifiers and take what we initialized there
public class TypeB extends Thing{
    public TypeB(int row, int col, char lab){
        super(row, col, 'b');
        this.isTypeB = true; //protected variable, can modify now
    }
    //return type is void as well
    public void maybeTurn(Random rand) {
        timeSinceLast = timeSinceLast + 1; //increment this since its for every 10th round we do

        if (timeSinceLast == 10) {
            timeSinceLast = 0; //set back to 0 so we dont need to do all that to do modulus or something else to find it
            //now just take code from the original DotChaser
            int i = rand.nextInt(3);
            if (i == 1){
                rightTurn();
            }else if (i == 2){
                leftTurn();
            }
        }
        step();
    }
}
//now time to redo the actual dot chaser
