package animal;

public class Rabbit extends Prey {
    public Rabbit(int id, int x, int y){
        super(id, x, y);
    }

    @Override
    public char getSymbol(){
        return 'R';
    }
    @Override
    public String toString(){
        return  String.format("Rabbit #%d @(%d, %d)", getId(), getX(), getY());
    }
}
