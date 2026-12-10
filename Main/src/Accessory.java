public interface Accessory {
    /**
     * Returns this accessory’s name.
     * @return accessory name
     */
    String getName();

    /**
     * Returns the slot type for this accessory.
     * @return accessory slot type
     */
    AccessoryType getType();

    /**
     * Returns the attack-speed bonus.
     * @return attack-speed bonus
     */
    int getBonusAttackSpeed();
    /**
     * Returns the Defense bonus.
     * @return Defense bonus
     */
    int getBonusDefense();
    /**
     * Returns the Magic Damage bonus.
     * @return Magic Damage bonus
     */
    int getBonusMagicDamage();
    /**
     * Returns the maximum Mana bonus.
     * @return Mana bonus
     */
    int getBonusMana();
    /**
     * Returns the maximum HP bonus.
     * @return HP bonus
     */
    int getBonusHP();

    enum AccessoryType {
        NECKLACE,
        CLOAK,
        BELT,
        GAUNTLET
    }
}