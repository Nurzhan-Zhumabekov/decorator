public class Main {
    public static void main(String[] args) {
        Character hero = new BasicCharacter();
        System.out.println(hero.getDescription() + " Attack: " + hero.getAttack() + " Defense: " + hero.getDefense());

        hero = new SwordDecorator(hero);
        hero = new ArmorDecorator(hero);
        hero = new MagicDecorator(hero);

        System.out.println(hero.getDescription() + " Attack: " + hero.getAttack() + " Defense: " + hero.getDefense());
    }
}