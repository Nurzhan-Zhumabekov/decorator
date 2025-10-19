public class ArmorDecorator extends CharacterDecorator {
    public ArmorDecorator(Character character) {
        super(character);
    }
    public String getDescription() {
        return super.getDescription() + " + Armor";
    }
    public int getDefense() {
        return super.getDefense() + 20;
    }
}