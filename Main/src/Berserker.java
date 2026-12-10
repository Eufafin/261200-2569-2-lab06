public class Berserker extends BaseCharacter {
    /**
     * Creates a Berserker with 200 HP, 30 Mana, level 1, and run speed 10.0.
     * effects: initializes a new Berserker
     */
    public Berserker() {
        super(200, 30, 1, 10.0);
    }

    /**
     * Equips a Sword. Other weapon types are rejected.
     * @param weapon weapon to equip
     * effects: stores the Sword, or prints a message when the type is unsupported
     */
    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Sword) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Berserker ใช้ได้เฉพาะ Sword");
        }
    }

    /**
     * Uses Strike against the target.
     * @param target character affected; must not be null
     * requires: at least 25 Mana
     * effects: delegates to Strike
     */
    @Override
    public void useSpecialAbility(Character target) {
        strike(target);
    }

    /**
     * Deals 10 damage plus weapon damage, or 10 when unarmed.
     * @param target character affected; must not be null
     * requires: at least 25 Mana
     * effects: spends 25 Mana, applies damage, and prints the damage; insufficient Mana prints a message and prevents the attack
     */
    public void strike(Character target) {
        int damage = 10;
        int manaCost = 25;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        if (weapon != null) {
            damage += weapon.getDamage();
        }

        target.takeDamage(damage);
        System.out.println("Berserker ใช้ Strike ทำความเสียหาย " + damage);
    }
}