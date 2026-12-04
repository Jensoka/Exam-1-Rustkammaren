public class Pilbage extends Vapen {
    private int antalPilar;

    public Pilbage(String namn, int skada, int skick, int antalPilar) {
        super(namn, skada, skick);
        setAntalPilar(antalPilar);
    }

    public int getAntalPilar() {
        return antalPilar;
    }

    public void setAntalPilar(int antalPilar) {
        if (antalPilar < 0) {
            this.antalPilar = 0;
            System.out.println(" Kogret till " + getNamn() + " kan inte ha färre än 0 pilar. Sätts till 0.");
        } else {
            this.antalPilar = antalPilar;
        }
    }

    @Override
    public void anfall() {
        if (antalPilar > 0) {
            antalPilar--;
            System.out.println("Henry spänner " + getNamn() + " och avfyrar en pil! (" + antalPilar + " pilar kvar)");
        } else {
            System.out.println("Henry famlar efter en pil, men kogret till " + getNamn() + " är helt tomt!");
        }
    }

    @Override
    public String visa() {
        return super.visa() + " | Pilar i kogret: " + antalPilar;
    }

    @Override
    public void reparera() {
        while (getSkick() < 100) {
            System.out.println("Henry vaxar bågsträngen och oljar in trästommen... (Skick just nu: " + getSkick() + " %)");
            setSkick(getSkick() + 5);
        }
        System.out.println(getNamn() + " är nu spänd, smidig och i nyskick! (" + getSkick() + " %)");
    }
}

