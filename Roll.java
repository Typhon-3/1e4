
public class Roll {
    int availableDice;
    int points;
    Dices dice;
    public Roll() {
        availableDice=6;
        points=0;
    }

    public void throw_dice() {
        dice=new Dices(availableDice);

    }

    private Dices calculate(Dices dice) {
        assert Constants.FACES==6;
        Boolean threePairs=true;
        Boolean fullStrait=true;
        for (int i=0; i<Constants.FACES;i++) {
            if (dice.count(i)!=2 && dice.count(i)!=0) {
                threePairs=false;
            }
        }
        if (threePairs) {
            return ()
        }
    }
}
