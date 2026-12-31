public class Main {
    public static void main(String[] args) {
        Guitar guitar = new Guitar();
        Drums drums = new Drums();
        Piano piano = new Piano();
        Clavichord clavichord = new Clavichord();
        InstrumentPlayer player = new InstrumentPlayer();

        try {
            player.play(guitar);
            player.play(drums);
            player.play(piano);
            player.play(clavichord);
        } catch (RuntimeException e) {
            throw new RuntimeException("🔇 Unknown instrument", e);
        }
            }
}

