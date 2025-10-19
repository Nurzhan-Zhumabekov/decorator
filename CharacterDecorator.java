abstract class CharacterDecorator implements Character {
    protected Character decoratedCharacter;
    public CharacterDecorator(Character character) {
        this.decoratedCharacter = character;
    }
    public String getDescription() {
        return decoratedCharacter.getDescription();
    }
    public int getAttack() {
        return decoratedCharacter.getAttack();
    }
    public int getDefense() {
        return decoratedCharacter.getDefense();
    }
}