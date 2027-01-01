public class Ghost extends Character {
    private final DamageStrategy DamageUnsupported = new DamageUnsupported();

    @Override
    public void attack() {
        System.out.println("The ghost casts a spooky spell.");
    }

    public void takeDamage(int points) {
        DamageUnsupported.takeDamage(points);
    }
}
