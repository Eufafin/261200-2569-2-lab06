public interface Character {
    /**
     * Returns the current HP.
     * @return current HP
     */
    int getHP();
    /**
     * Returns the maximum HP, including applicable equipment bonuses.
     * @return maximum HP
     */
    int getMaxHP();

    /**
     * Returns the current Mana.
     * @return current Mana
     */
    int getMana();
    /**
     * Returns the maximum Mana, including applicable equipment bonuses.
     * @return maximum Mana
     */
    int getMaxMana();

    /**
     * Returns the current level.
     * @return character level
     */
    int getLevel();
    /**
     * Returns a summary of this character and its equipment.
     * @return formatted character information
     */
    String getInfo();
    /**
     * Returns movement speed.
     * @return run speed
     */
    double getRunSpeed();
    /**
     * Returns attack speed after equipment bonuses and penalties.
     * @return attack speed, at least zero
     */
    double getAttackSpeed();

    /**
     * Attacks the target with this character’s normal attack.
     * @param target character that receives the attack; must not be null
     * effects: may reduce the target’s HP
     */
    void attack(Character target);
    /**
     * Applies incoming damage after Defense.
     * @param damage incoming damage; must be nonnegative
     * effects: reduces this character’s HP, which cannot go below zero
     */
    void takeDamage(int damage);

    /**
     * Equips a weapon supported by this character.
     * @param weapon supported weapon; must not be null
     * effects: replaces the equipped weapon and may change equipment-based stats
     */
    void equipWeapon(Weapon weapon);
    /**
     * Removes the equipped weapon.
     * effects: clears the weapon slot and may change equipment-based stats
     */
    void unequipWeapon();

    /**
     * Equips a shield.
     * @param shield shield to equip; must not be null
     * effects: replaces the equipped shield and changes Defense
     */
    void equipShield(Shield shield);
    /**
     * Removes the equipped shield.
     * effects: clears the shield slot and changes Defense
     */
    void unequipShield();

    /**
     * Equips an accessory in its matching slot.
     * @param accessory accessory to equip; must not be null
     * effects: replaces an accessory already in that slot and may change character stats
     */
    void equipAccessory(Accessory accessory);
    /**
     * Removes an accessory from the selected slot.
     * @param type accessory slot to clear; must not be null
     * effects: clears the selected slot and may change character stats
     */
    void unequipAccessory(Accessory.AccessoryType type);

    /**
     * Uses this character’s special ability against a target.
     * @param target character affected by the ability; must not be null
     * requires: this character has enough Mana for the ability
     * effects: may spend Mana and reduce the target’s HP
     */
    void useSpecialAbility(Character target);
}