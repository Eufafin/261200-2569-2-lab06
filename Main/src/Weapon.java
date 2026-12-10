public interface Weapon {
    /**
     * Returns this weapon’s level.
     * @return weapon level
     */
    int getLevel();
    /**
     * Returns this weapon’s damage.
     * @return weapon damage
     */
    int getDamage();
    /**
     * Returns the attack-speed penalty from this weapon.
     * @return speed decrease
     */
    double getSpeedDecrease();
    /**
     * Returns this weapon’s name.
     * @return weapon name
     */
    String getName();

    /**
     * Raises this weapon’s level by one and damage by five.
     * effects: changes this weapon’s level and damage
     */
    void levelUp();
}