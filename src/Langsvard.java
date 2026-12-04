public class Langsvard extends Vapen {

    public Langsvard(String namn, int skada, int skick){
        super(namn, skada, skick);
    }


    @Override
    public void anfall() {
        System.out.println("Henry svingar " + getNamn() + " i en snabb båge och avslutar med en stöt! (Skada: " + getSkada() + ")");
    }

    @Override
    public void reparera() {
        while (getSkick() < 100) {
            System.out.println("Henry trampar på slipstenen... (Skick just nu: " + getSkick() + " %)");
            setSkick(getSkick() + 10);
        }
        System.out.println(getNamn() + " blänker nu i nyskick! (" +getSkick() + " %)");

    }
}
