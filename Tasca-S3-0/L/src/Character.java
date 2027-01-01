public abstract class Character implements DamageStrategy{

    public void attack() {
        System.out.println("The character attacks with a weapon.");
    }

    @Override
    public abstract void takeDamage(int points);
}
