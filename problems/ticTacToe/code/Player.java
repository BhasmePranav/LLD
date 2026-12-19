package code;

public class Player {

    int id;
    String name;
    Symbol sign;
    int score;


    public Player(int id, String name, Symbol sign)
    {
        this.id = id;
        this.name = name;
        this.sign = sign;
    }


    public int getId()
    {
        return this.id;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore()
    {
        score = getScore() + 1;
    }

    public Symbol getSign() {
        return sign;
    }

    public void setSign(Symbol sign) {
        this.sign = sign;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int autoIncrementId()
    {
        id++;
        return id;
    }

}
