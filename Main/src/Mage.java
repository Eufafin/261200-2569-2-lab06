public class Mage extends BaseCharacter {
    /**
     * Creates a Mage with 100 HP, 200 Mana, level 1, and run speed 8.0.
     * effects: initializes a new Mage
     */
    public Mage() {
        super(100, 200, 1, 8.0);
    }

    /**
     * Equips a Wand. Other weapon types are rejected.
     * @param weapon weapon to equip
     * effects: stores the Wand, or prints a message when the type is unsupported
     */
    @Override
    public void equipWeapon(Weapon weapon) {
        if (weapon instanceof Wand) {
            super.equipWeapon(weapon);
        } else {
            System.out.println("Mage ใช้ได้เฉพาะ Wand");
        }
    }

    /**
     * Casts a spell against the target.
     * @param target character affected; must not be null
     * requires: at least 20 Mana
     * effects: delegates to Cast Spell
     */
    @Override
    public void useSpecialAbility(Character target) {
        castSpell(target);
    }

    /**
     * Deals 25 damage plus equipped Magic Damage and weapon damage.
     * @param target character affected; must not be null
     * requires: at least 20 Mana
     * effects: spends 20 Mana, applies damage, and prints the damage; insufficient Mana prints a message and prevents the attack
     */
    public void castSpell(Character target) {
        int manaCost = 20;

        if (mana < manaCost) {
            System.out.println("Mana ไม่พอ");
            return;
        }

        mana -= manaCost;

        int damage = 25 + getBonusMagicDamage();
        if (weapon != null) {
            damage += weapon.getDamage();
        }
        target.takeDamage(damage);

        System.out.println("Mage ใช้เวทมนตร์ ทำความเสียหาย " + damage);
    }
}