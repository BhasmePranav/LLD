package code;

public class RuleFactory {

    public Rule getRules(String gameType)
    {
        if(gameType.equalsIgnoreCase("standard"))  return new StandardRules();
        else return new StandardRules();
    }
}
