import java.util.*; //import this first since dot chaser has it

public abstract class Thing {
    protected int row;
    protected int col;
    protected int dir;
    protected int timeSinceLast; //make these protected instead of public
    protected char lab; //protected again however no intialization, its abstract
    protected Random rand = new Random();//again, set to protected without anything intialized
    protected boolean isTypeB; //same with this
    protected boolean isTypeC;// make this for typeC created Later


//as above we created an abstract class, now we need to define those things inside of it
    public Thing(int row, int col, char lab) {
        //what this constructor needs to know: its row, column, and the lab variable including direction
        this.row = row;
        this.col = col;
        this.lab = lab;
        this.dir = rand.nextInt(4); //to start in a random direction we pick since this gives us an integer between 0-4 (North, East, South, West)
    }

    public void rightTurn() {
        dir = (dir +1) % 4; //just steal this from the original DotChaser, dont want them to be 
    }

    public void leftTurn() {
        dir = (dir + 3) % 4; //steal this again from DotChaser and change it from  to protected (for encapsulation)
    }
    //again, change this from  to protected so its only viewable and can be modified by subclasses
    //also, remove the t from everything. We dont need parameters and dont want them for this.
    public void step() {
        final int []dc = {0, 1, 0, -1};
        final int []dr = {-1, 0, 1, 0};
        row += dr[dir];
        col += dc[dir]; //making sure these move the right way according to step
    }

    public abstract void maybeTurn(Random rand); //for the polymorphism, also is necessary in instructions

    //do toString method to return a string of the three variables we want to return
    public String toString() {
        return row + " " + col + " " + lab;
    }
}


    