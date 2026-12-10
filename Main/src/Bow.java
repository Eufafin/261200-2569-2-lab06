public class Bow implements Weapon {
    private String name;
    private int level;
    private int damage;
    private double speedDecrease;

    /**
     * Creates a Bow with the supplied values.
     * @param name item name
     * @param level starting level
     * @param damage starting damage
     * @param speedDecrease attack-speed penalty
     * effects: initializes this item
     */
    public Bow(String name, int level, int damage, double speedDecrease) {
        this.name = name;
        this.level = level;
        this.damage = damage;
        this.speedDecrease = speedDecrease;
    }


    @Override
    public String getName() {
        return name;
    }


    @Override
    public int getLevel() {
        return level;
    }


    @Override
    public int getDamage() {
        return damage;
    }


    @Override
    public double getSpeedDecrease() {
        return speedDecrease;
    }


    @Override
    public void levelUp() {
        level++;
        damage += 5;
    }
}