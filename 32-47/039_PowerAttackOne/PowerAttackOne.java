public class PowerAttackOne {
    public static void main(String[] args) {
        int STRENGTH = 3;
        int monsterHealth = 13;
        int monsterAC = 11;
        int damage = 0;
        while (monsterHealth > 0) {
            int attackRoll = ((int)(Math.random() * 10) + 1) + STRENGTH;
            System.out.println("Attack roll: " + attackRoll);
            if (attackRoll >= monsterAC) {
                System.out.println("Hit!");
                damage = ((int)(Math.random() * 3) + 1) + 3;
                monsterHealth -= damage;
                System.out.println("Damage: " + damage);
                System.out.println("Monster health: " + monsterHealth);
            } else {
                System.out.println("Miss!");
            }
        }
    }
}
//YAY! DND! This will help with my character creator.