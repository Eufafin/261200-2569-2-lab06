public class Wand implements Weapon {
    private String name;
    private int level;
    private int damage;
    private double speedDecrease;
    private int bonusMana;

    /**
     * Creates a Wand with the supplied values.
     * @param name item name
     * @param level starting level
     * @param damage starting damage
     * @param bonusMana maximum Mana bonus
     * @param speedDecrease attack-speed penalty
     * effects: initializes this item
     */
    public Wand(String name, int level, int damage, int bonusMana, double speedDecrease) {
        this.name = name;
        this.level = level;
        this.damage = damage;
        this.bonusMana = bonusMana;
        this.speedDecrease = speedDecrease;
    }

    /**
     * Returns this Wand’s maximum Mana bonus.
     * @return Mana bonus
     */
    public int getBonusMana(){ return bonusMana; }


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