class SwordDecorator extends CharacterDecorator {
    public SwordDecorator(Character character) {
        super(character);
    }
    public String getDescription() {
        return super.getDescription() + " + Sword";
    }
    public int getAttack() {
        return super.getAttack() + 15;
    }
}
