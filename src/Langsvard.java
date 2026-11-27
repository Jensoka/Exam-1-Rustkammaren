public class Langsvard extends Vapen {

    public Langsvard(String namn, int skada, int skick){
        super(namn, skada, skick);
    }

    @Override
    public void anfall() {
        System.out.println("Henry svingar " + getNamn() + "i en snabb båge och avslutar med en stöt! (Skada: " + getSkada() + ")");
    }
}
