public class Stridshammare extends Vapen {
    private int pansarbrytandeBonus;

    public Stridshammare(String namn, int skada, int skick, int pansarbrytandeBonus) {
        super(namn, skada, skick);
        this.pansarbrytandeBonus = pansarbrytandeBonus;
    }

    public int getPansarbrytandeBonus() {
        return pansarbrytandeBonus;
    }

    @Override
    public String visa() {
        return super.visa() + " | Pansarbrytande bonus: +" + pansarbrytandeBonus;
    }

    @Override
    public void anfall() {
        int totalSkada = getSkada() + pansarbrytandeBonus;
        System.out.println("Henry drämmer " + getNamn() + " rakt i fiendens hjälm! Krossar plåtrustning för " + totalSkada + " i total skada"  + " (Skada: " + getSkada() + ", Pansarkrossbonus +" + getPansarbrytandeBonus() + ")");
    }
}
