public abstract class Fine implements iFine {

    protected String name;
    protected int speed;
    protected int finePayable;

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public int getFinePayable() {
        return finePayable;
    }

    public int calulateFine() {
        if (speed >= 120 speed * 10.20)
            return finePayable;

            else
                return finePayable;
    }
}
