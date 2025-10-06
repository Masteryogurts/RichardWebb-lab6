import java.util.*;//import this just in case, may or may not be used

//same thing as with TypeA, we can super into Thing using the number of parameters as identifiers and take what we initialized there
public class TypeC extends Thing{

    private boolean zigzag; //gonna make boolean for zigzag so I can say if true turn right if false turn left and alternate constantly
    public TypeC(int row, int col, char lab){
        super(row, col, 'y');
        this.isTypeC = true; //protected variable, can modify now
    }
    //return type is void as well
    public void maybeTurn(Random rand) {
        if (zigzag == true){
            rightTurn();
        }else{
            leftTurn();
        }
        zigzag = !zigzag; //set to false so it goes to left on the next step
        step();

    }
}

