public class Die {
    short dots;
    public Die(){
        this.dots = (short) (Math.random()*(Constants.FACES)+1);
    }
    public Die(short dots) {
        this.dots=dots;
    }
    public Die(int dots) {
        this.dots=(short) dots;
    }
}
