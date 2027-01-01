public class DamageUnsupported implements DamageStrategy{
    @Override
    public void takeDamage(int points) {
        System.out.println("Operation not supported: the character cannot take damage.");
    }
}