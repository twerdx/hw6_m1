//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Boss boss = new Boss();
        boss.setHealth(1000);
        boss.setDamage(80);

        Weapon bossWeapon = new Weapon();
        bossWeapon.setWeaponName("Flame Sword");
        bossWeapon.setWeaponType(WeaponType.SWORD);
        boss.setWeapon(bossWeapon);

        System.out.println(boss.printInfo());

        Skeleton skeleton1 = new Skeleton();
        skeleton1.setHealth(300);
        skeleton1.setDamage(25);

        Weapon bow = new Weapon();
        bow.setWeaponName("Long Bow");
        bow.setWeaponType(WeaponType.BOW);
        skeleton1.setWeapon(bow);
        skeleton1.setArrows(50);

        Skeleton skeleton2 = new Skeleton();
        skeleton2.setHealth(280);
        skeleton2.setDamage(30);

        Weapon magicBow = new Weapon();
        magicBow.setWeaponName("Dark Bow");
        magicBow.setWeaponType(WeaponType.BOW);
        skeleton2.setWeapon(magicBow);
        skeleton2.setArrows(70);

        System.out.println(skeleton1.printInfo());
        System.out.println(skeleton2.printInfo());
    }
}