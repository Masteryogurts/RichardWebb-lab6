import java.util.*;//import this just in case, may or may not be used

//same thing as with TypeA, we can super into Thing using the number of parameters as identifiers and take what we initialized there
public class TypeC extends Thing{

    private int count; //gonna make a count for typeC
    public TypeC(int row, int col, char lab){
        super(row, col, 'y');
        this.isTypeC = true; //protected variable, can modify now
    }
    //return type is void as well
    protected void movement() {
        //make it a little different than last time
        //im not entirely sure this works, its suppossed to be that afer an even number if steps it goes right
        //This hopefully zig zags? I didnt do the random integer tho... im confusing myself
        if (count % 2 == 0){
            rightTurn();
        }else{
            leftTurn();
        }
        step();
        count++;

    }
}

