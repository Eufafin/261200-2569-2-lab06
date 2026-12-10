public class Archer extends BaseCharacter {
    int shot = 10;
    /**
     * Creates an Archer with 120 HP, 50 Mana, level 1, and run speed 15.0.
     * effects: initializes a new Archer
     */
    public Archer() {
        super(120, 50, 1, 15.0);
    }
    /**
     * Equips a Bow. Other weapon types are rejected.
     * @param weapon weapon to equip
     * effects: stores the Bow, or prints a message when the type is unsupported
     */
    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Bow) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Archer ใช้ได้เฉพาะ Bow");
        }
    }

    /**
     * Uses Rapid Fire against the target.
     * @param target character affected; must not be null
     * requires: at least 40 Mana
     * effects: delegates to Rapid Fire
     */
    @Override
    public void useSpecialAbility(Character target) {
        rapidFire(target);
    }

    /**
     * Fires ten shots as one attack. Damage is based on the equipped weapon, or is 10 when unarmed.
     * @param target character affected; must not be null
     * requires: at least 40 Mana
     * effects: spends 40 Mana and applies the volley damage; prints a message if Mana is insufficient
     */
    public void rapidFire(Character target) {

        int damage = 10;
        int manaCost = 40;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        if (weapon != null) {
            damage = (int) (shot * (1 + (0.05*weapon.getDamage())));
        }
            target.takeDamage(damage);
    }
}