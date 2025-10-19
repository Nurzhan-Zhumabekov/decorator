public class MagicDecorator extends CharacterDecorator {
    public MagicDecorator(Character character) {
        super(character);
    }
    public String getDescription() {
        return super.getDescription() + " + Magic Power";
    }
    public int getAttack() {
        return super.getAttack() + 10;
    }
}