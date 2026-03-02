public class Dices {
    Die[] dices;
    int value;
    public Dices(int amount){
        dices=new Die[amount];
        for (int i=0; i<dices.length; i++) {
            dices[i]=new Die();
        }
    }
    public void add(Die die) {
        
    }
    public int count(int target_dots) {
        int counter=0;
        for (Die die : dices) {
            if (die.dots==target_dots) {
                counter++;
            }
        }
        return counter;
    }
    public Boolean is_three_pairs() {
        if 
    } 
}
