public class InstrumentPlayer {

    public InstrumentPlayer() {
    }

    public void play(Object instrument) {
        if (!(instrument instanceof Instrument)) {
            throw new IllegalArgumentException("Unknown instrument: " + instrument.getClass().getSimpleName());
        }
        ((Instrument) instrument).play();
    }
}